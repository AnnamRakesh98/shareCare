package com.sharecare.controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sharecare.dto.BloodDonationStatusDTO;
import com.sharecare.dto.BloodDonorEligibileResponseDTO;
import com.sharecare.dto.BloodRequestAcceptance;
import com.sharecare.dto.BloodRequestDTO;
import com.sharecare.dto.UserDTO;
import com.sharecare.dto.UserResponseQuestionaryDTO;
import com.sharecare.dto.UserResponsesWrapper;
import com.sharecare.entity.BloodRequest;
import com.sharecare.entity.Notification;
import com.sharecare.entity.User;
import com.sharecare.repository.BloodRequestRepository;
import com.sharecare.repository.UserRepository;
import com.sharecare.services.BloodDonorEligibilityService;
import com.sharecare.services.BloodRequestService;
import com.sharecare.services.NotificationService;
import com.sharecare.services.UserService;

@RestController
@RequestMapping("/eligibility")
public class BloodDonationEligibilityController {

	 private final UserRepository userRepository;

	    public BloodDonationEligibilityController(UserRepository userRepository) {
	        this.userRepository = userRepository;
	    }
    @Autowired
    private BloodDonorEligibilityService eligibilityService;

    @Autowired
    private UserService userService;

    @Autowired
    private BloodRequestRepository bloodRequestRepository;

    @Autowired
    private BloodRequestService bloodRequestService;

    @Autowired
    private NotificationService notificationService;

    @PostMapping("/check/{mobileNumber}/{notificationId}")
    public ResponseEntity<UserResponseQuestionaryDTO> checkEligibility(
            @PathVariable String mobileNumber, 
            @PathVariable String notificationId, 
            @RequestBody UserResponsesWrapper userResponsesWrapper) {
        
        try {
            // Validate notification existence
            Notification notification = notificationService.findNotificationById(notificationId);
            if (notification == null) {
                return createErrorResponse("Notification not found with ID: " + notificationId, HttpStatus.NOT_FOUND);
            }

            // Validate user existence
            User user = userService.findUserByMobileNumber(Long.parseLong(mobileNumber));
            if (user == null) {
                return createErrorResponse("User not found with this mobile number: " + mobileNumber, HttpStatus.NOT_FOUND);
            }

            // Evaluate donor eligibility
            List<BloodDonorEligibileResponseDTO> userResponses = userResponsesWrapper.getUserResponses();
            boolean isEligible = eligibilityService.evaluateEligibility(userResponses);
            
            // Store eligibility message
            String message = isEligible ? "You are eligible to donate blood." : "You are not eligible to donate blood.";
            UserResponseQuestionaryDTO response = userService.storeEligibilityMessage(mobileNumber, message);

            if (isEligible) {
                updateBloodRequestWithAcceptance(user, notification);
            }
            
            return ResponseEntity.status(response.getStatus()).body(response);

        } catch (NumberFormatException e) {
            return createErrorResponse("Invalid mobile number format: " + mobileNumber, HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            return createErrorResponse("An error occurred while checking eligibility: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    private void updateBloodRequestWithAcceptance(User user, Notification notification) {
        ObjectId bloodRequestId = new ObjectId(notification.getRequesterDetails().getId());
        BloodRequest bloodRequest = bloodRequestService.findBloodRequestById(bloodRequestId);

        if (bloodRequest != null) {
            // ✅ Add Donor Acceptance Details to Blood Request
            BloodRequestAcceptance acceptance = new BloodRequestAcceptance(
                user.getId().toHexString(), notification.getId(), true, false,false
            );
            bloodRequest.getAcceptedDonors().add(acceptance);
            bloodRequestRepository.save(bloodRequest);

            // ✅ Ensure `requesterDetails` Exists in Notification
            if (notification.getRequesterDetails() == null) {
                notification.setRequesterDetails(new BloodRequestDTO());
            }

            // ✅ Ensure `acceptedDonors` Array is Initialized Inside `requesterDetails`
            if (notification.getRequesterDetails().getAcceptedDonors() == null) {
                notification.getRequesterDetails().setAcceptedDonors(new ArrayList<>());
            }

            // ✅ Add Donor Acceptance Details to `acceptedDonors` Inside `requesterDetails`
            if (!notification.getRequesterDetails().getAcceptedDonors().contains(acceptance)) {
                notification.getRequesterDetails().getAcceptedDonors().add(acceptance);
            }

            // ✅ Save Updated Notification
            notificationService.updateNotification(notification);
        }
    }


  
    private ResponseEntity<UserResponseQuestionaryDTO> createErrorResponse(String message, HttpStatus status) {
        UserResponseQuestionaryDTO response = new UserResponseQuestionaryDTO();
        response.setSucess(false);
        response.setEligibilityMessage(message);
        response.setStatus(status.value());
        response.setBloodDonationConsent(false);
        return ResponseEntity.status(status).body(response);
    }
//	.........................Blood Donation Status......................................................................
    @PostMapping("/donated/{donorId}/{notificationId}")
    public ResponseEntity<BloodDonationStatusDTO> markDonorAsDonated(
        @PathVariable String donorId,
        @PathVariable String notificationId
    ) {
        Optional<User> donorOpt = userRepository.findById(new ObjectId(donorId));

        BloodDonationStatusDTO response = new BloodDonationStatusDTO();

        if (donorOpt.isEmpty()) {
            response.setMessage("Donor not found");
            response.setStatus(HttpStatus.NOT_FOUND.value());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        User donor = donorOpt.get();
        donor.setBloodDonationStatus(true);
        donor.setBloodDonatedDate(LocalDate.now().toString());

        userRepository.save(donor);

        // ✅ Call notification update method with donorId and notificationId
        notificationService.updateDonorDonationStatus(donorId, notificationId);

        response.setBloodDonationStatus(true);
        response.setBloodDonatedDate(donor.getBloodDonatedDate());
        response.setMessage("Thank you for your generous blood donation!");
        response.setStatus(HttpStatus.OK.value());

        return ResponseEntity.ok(response);
    }

}
