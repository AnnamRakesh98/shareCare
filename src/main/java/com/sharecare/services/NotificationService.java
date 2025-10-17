package com.sharecare.services;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.bson.types.ObjectId;
import org.springframework.stereotype.Service;

import com.sharecare.dto.BloodRequestDTO;
import com.sharecare.dto.UserDTO;
import com.sharecare.entity.BloodRequest;
import com.sharecare.entity.Notification;
import com.sharecare.entity.User;
import com.sharecare.repository.BloodRequestRepository;
import com.sharecare.repository.NotificationRepository;
import com.sharecare.repository.UserRepository;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;
    private final BloodRequestRepository bloodRequestRepository;

    public NotificationService(NotificationRepository notificationRepository, UserRepository userRepository,BloodRequestRepository bloodRequestRepository) {
        this.notificationRepository = notificationRepository;
        this.userRepository = userRepository;
        this.bloodRequestRepository=bloodRequestRepository;
    }

    /**
     * Sends a notification to eligible donors when a blood request is created.
     */
    public void sendNotification(BloodRequestDTO dto, String requesterMobileNumber, List<String> donorIds) {
        System.out.println("sendNotification() called for: " + requesterMobileNumber + ", Donor IDs: " + donorIds);

        List<String> eligibleDonors = donorIds.stream()
            .map(id -> {
                Optional<User> optionalDonor = userRepository.findById(new ObjectId(id));
                if (optionalDonor.isPresent()) {
                    User donor = optionalDonor.get();
                    System.out.println("Checking eligibility for donor: " + donor.getId() + ", Last Donation: " + donor.getBloodDonatedDate());
                    return isEligibleForNotification(donor) ? donor.getId().toHexString() : null;
                } else {
                    System.err.println("Donor ID not found in DB: " + id);
                    return null;
                }
            })
            .filter(Objects::nonNull) // Remove nulls (ineligible donors or not found)
            .toList();

        if (eligibleDonors.isEmpty()) {
            System.out.println("No eligible donors found. Skipping notification.");
            return;
        }

        Notification notification = new Notification();
        notification.setRequesterDetails(dto);
        notification.setRequesterMobileNumber(requesterMobileNumber);
        notification.setDonorIds(eligibleDonors);
        notification.setActions(new String[]{"Accept", "Reject"});
        notification.setType("BLOOD_REQUEST");

        try {
            notificationRepository.save(notification);
            System.out.println("Notification saved successfully: " + notification);
        } catch (Exception e) {
            System.err.println("Error saving notification: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Checks if a donor is eligible for notifications (i.e., hasn't donated in the last 3 months).
     */
////    private boolean isEligibleForNotification(User donor) {
//        if (donor == null || donor.getBloodDonatedDate() == null || donor.getBloodDonatedDate().trim().isEmpty()) {
//            System.out.println("Donor " + donor.getId() + " is not eligible due to missing donation date.");
//            return false; // If last donation date is null or empty, donor is not eligible
//        }
//
//        try {
//            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd"); // Ensure date format is correct
//            LocalDate lastDonation = LocalDate.parse(donor.getBloodDonatedDate(), formatter);
//            LocalDate threeMonthsAgo = LocalDate.now().minusMonths(3);
//            
//            boolean isEligible = lastDonation.isBefore(threeMonthsAgo);
//            System.out.println("Donor " + donor.getId() + " eligibility: " + isEligible);
//            return isEligible;
//        } catch (DateTimeParseException e) {
//            System.err.println("Invalid date format for donor: " + donor.getId() + ", date: " + donor.getBloodDonatedDate());
//            return false; // If parsing fails, assume donor is not eligible
//        }
//    }

    private boolean isEligibleForNotification(User donor) {
        if (donor == null || donor.getBloodDonatedDate() == null || donor.getBloodDonatedDate().trim().isEmpty()) {
            System.out.println("Donor " + donor.getId() + " is not eligible due to missing donation date.");
            return true; // Change to `true` if you want to notify even if there's no donation history
        }

        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate lastDonation = LocalDate.parse(donor.getBloodDonatedDate(), formatter);
            LocalDate threeMonthsAgo = LocalDate.now().minusMonths(3);
            
            boolean isEligible = lastDonation.isBefore(threeMonthsAgo);
            System.out.println("Donor " + donor.getId() + " eligibility: " + isEligible);
            return isEligible;
        } catch (DateTimeParseException e) {
            System.err.println("Invalid date format for donor: " + donor.getId() + ", date: " + donor.getBloodDonatedDate());
            return false;
        }
    }


    /**
     * Fetches a notification by ID.
     */
    public Notification findNotificationById(String notificationId) {
        return notificationRepository.findById(notificationId).orElse(null);
    }

    /**
     * Retrieves notifications for a requester by mobile number.
     */
    public List<Notification> getNotificationByMobileNumber(String mobileNumber) {
        return notificationRepository.findByRequesterMobileNumber(mobileNumber);
    }

    /**
     * Handles donor's response (`accept` or `reject`).
     */
    public String handleDonorResponse(String donorId, String notificationId, String action) {
        Notification notification = findNotificationById(notificationId);
        if (notification == null) {
            return "Notification not found.";
        }

        if (!notification.getDonorIds().contains(donorId)) {
            return "Invalid donor ID for this notification.";
        }

        if ("accept".equalsIgnoreCase(action)) {
            return "Donor accepted. Please complete the questionnaire.";
        } else if ("reject".equalsIgnoreCase(action)) {
            notification.getDonorIds().remove(donorId);
            if (notification.getDonorIds().isEmpty()) {
                notificationRepository.deleteById(notificationId);
                return "Notification deleted as the last donor rejected the request.";
            } else {
                notificationRepository.save(notification);
                return "Donor removed from the notification.";
            }
        } else {
            return "Invalid action. Please use 'accept' or 'reject'.";
        }
    }

    /**
     * Sends a notification to the requester when a donor is found.
     */
    public void sendNotificationToRequester(UserDTO userDTO) {
        if (userDTO.getId() == null || userDTO.getId().isBlank()) {
            return;
        }

        // Avoid duplicate "DONOR_ACCEPTED" notifications
        List<Notification> existingNotifications = notificationRepository.findByDonorIdAndType(userDTO.getId(), "DONOR_ACCEPTED");
        if (!existingNotifications.isEmpty()) {
            return;
        }

        Notification newNotification = new Notification();
        newNotification.setRequesterMobileNumber(userDTO.getMobileNumber());
        newNotification.setRequesterDetails(null);
        newNotification.setDonorIds(new ArrayList<>(List.of(userDTO.getId())));
        newNotification.setDonorDetails(userDTO);
        newNotification.setActions(new String[]{"Donor Eligible"});
        newNotification.setType("DONOR_ACCEPTED");

        notificationRepository.save(newNotification);
    }

    /**
     * Retrieves notifications for a donor where the type is "BLOOD_REQUEST".
     */
    public List<Notification> getNotificationsForDonor(String donorId) {
        if (donorId == null || donorId.isBlank()) {
            return Collections.emptyList();
        }
        return notificationRepository.findByDonorIdAndType(donorId, "BLOOD_REQUEST");
    }

    /**
     * Retrieves notifications for a donor where the type is "DONOR_ACCEPTED".
     */
    public List<Notification> getDonorAcceptedNotificationsForReceiver(String donorId) {
        if (donorId == null || donorId.isBlank()) {
            return Collections.emptyList();
        }
        return notificationRepository.findByDonorIdAndType(donorId, "DONOR_ACCEPTED");
    }
    public Notification updateNotification(Notification notification) {
        return notificationRepository.save(notification);
    }
// ----------------------------Blood Donation updation status in notification------------------------------------------------   
    public void updateDonorDonationStatus(String donorId, String requestNotificationId) {
        try {
            // Step 1: Find the requested notification
            Optional<Notification> requestNotificationOpt = notificationRepository.findById(requestNotificationId);
            if (requestNotificationOpt.isEmpty()) {
                throw new RuntimeException("Requested Notification not found for ID: " + requestNotificationId);
            }

            Notification requestNotification = requestNotificationOpt.get();
            boolean isRequestUpdated = false;

            // Step 2: Update accepted donors in request notification
            if (requestNotification.getRequesterDetails() != null &&
                requestNotification.getRequesterDetails().getAcceptedDonors() != null) {

                for (var acceptance : requestNotification.getRequesterDetails().getAcceptedDonors()) {
                    if (acceptance.getDonorId() != null && acceptance.getDonorId().equals(donorId)) {
                        acceptance.setBloodDonationStatus(true);
                        isRequestUpdated = true;
                        break;
                    }
                }
            }

            // Step 3: Update `BloodRequest` entity
            Optional<BloodRequest> bloodRequestOpt = bloodRequestRepository.findById(new ObjectId(requestNotification.getRequesterDetails().getId()));

            if (bloodRequestOpt.isPresent()) {
                BloodRequest bloodRequest = bloodRequestOpt.get();

                for (var acceptedDonor : bloodRequest.getAcceptedDonors()) {
                    if (acceptedDonor.getDonorId().equals(donorId)) {
                        acceptedDonor.setBloodDonationStatus(true);
                        break;
                    }
                }

                // ✅ Save the updated BloodRequest
                bloodRequestRepository.save(bloodRequest);
            }

            // Step 4: Update donor details in the accepted notification
            List<Notification> acceptedNotifications = notificationRepository.findByDonorIdAndType(donorId, "DONOR_ACCEPTED");

            if (acceptedNotifications.isEmpty()) {
                throw new RuntimeException("No accepted notifications found for donor ID: " + donorId);
            }

            boolean isAcceptedUpdated = false;

            for (Notification acceptedNotification : acceptedNotifications) {
                if (acceptedNotification.getDonorDetails() != null &&
                    acceptedNotification.getDonorDetails().getId().equals(donorId)) {
                    
                    acceptedNotification.getDonorDetails().setBloodDonationStatus(true);
                    isAcceptedUpdated = true;

                    // Save the updated accepted notification
                    notificationRepository.save(acceptedNotification);
                    break;
                }
            }

            // Step 5: Save the updated request notification
            if (isRequestUpdated) {
                notificationRepository.save(requestNotification);
            }

            // Step 6: Update User Table for donor (without setting Thank You Message)
            Optional<User> donorOpt = userRepository.findById(new ObjectId(donorId));
            if (donorOpt.isPresent()) {
                User donor = donorOpt.get();
                donor.setBloodDonationStatus(true);
                userRepository.save(donor);
            }

            if (!isAcceptedUpdated) {
                throw new RuntimeException("No updates made in accepted notification.");
            }
        } catch (Exception e) {
            throw new RuntimeException("Error updating donor donation status: " + e.getMessage(), e);
        }
    }



}
