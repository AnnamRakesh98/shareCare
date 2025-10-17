package com.sharecare.services;

import java.util.ArrayList;
import java.util.Base64;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.sharecare.dto.BloodRequestDTO;
import com.sharecare.dto.RewardResponseDTO;
import com.sharecare.dto.UserResponseDTO;
import com.sharecare.entity.BloodRequest;
import com.sharecare.entity.Notification;
import com.sharecare.entity.User;
import com.sharecare.repository.BloodRequestRepository;
import com.sharecare.repository.NotificationRepository;
import com.sharecare.repository.UserRepository;
import com.sharecare.utils.Base64CompressionUtil;

@Service
public class BloodRequestServiceImpl implements BloodRequestService {

    @Autowired
    private BloodRequestRepository bloodRequestRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private NotificationService notificationService;
    @Autowired
    private NotificationRepository notificationRepository;


    public UserResponseDTO createBloodRequest(BloodRequestDTO dto, String mobileNumber) {
        Optional<User> existingUserOpt = userRepository.findByMobileNumber(Long.parseLong(mobileNumber));
        if (existingUserOpt.isEmpty()) {
            return new UserResponseDTO(false, null, "User not found with given mobile number", 404);
        }

        User existingUser = existingUserOpt.get();
        BloodRequest bloodRequest = mapDTOtoEntity(dto);
        bloodRequest.setRequesterContactNumber(mobileNumber);
        
        BloodRequest savedRequest = bloodRequestRepository.save(bloodRequest);

        if (existingUser.getBloodRequests() == null) {
            existingUser.setBloodRequests(new ArrayList<>());
        }
        existingUser.getBloodRequests().add(savedRequest);
        userRepository.save(existingUser);

        String requestedBloodType = bloodRequest.getBloodGroupNeeded().toUpperCase();
        List<User> eligibleDonors = userRepository.findAll().stream()
        	    .filter(user -> user.getBloodType() != null && isEligibleDonor(user.getBloodType().toUpperCase(), requestedBloodType))
        	    .toList();


        BloodRequestDTO savedDTO = mapEntityToDTO(bloodRequest);
        
        if (!eligibleDonors.isEmpty()) {
            List<String> donorIds = eligibleDonors.stream()
                    .map(user -> user.getId().toHexString())
                    .toList();

            notificationService.sendNotification(savedDTO, mobileNumber, donorIds);
            
            return new UserResponseDTO(true, bloodRequest, "Blood request created and notifications sent to eligible donors", 200);
        }

        return new UserResponseDTO(true, bloodRequest, "Blood request created but no eligible donors found", 200);
    }

    private boolean isEligibleDonor(String donorBloodType, String requestedBloodType) {
        if (donorBloodType.equals(requestedBloodType)) {
            return true;
        }
        if (donorBloodType.equals("O+")) {
            return requestedBloodType.endsWith("+");
        }
        if (donorBloodType.equals("O-")) {
            return true;
        }
        return false;
    }

    @Override
    public UserResponseDTO getAllBloodRequest() {
        List<BloodRequest> bloodRequests = bloodRequestRepository.findAll();
        return bloodRequests.isEmpty() ?
                new UserResponseDTO(false, null, "No blood request found", 400) :
                new UserResponseDTO(true, bloodRequests, "Blood requests retrieved successfully", 200);
    }

    @Override
    public UserResponseDTO getBloodRequestsByMobileNumber(String mobileNumber) {
        List<BloodRequest> requests = bloodRequestRepository.findByMobileNumber(mobileNumber);
        return requests.isEmpty() ?
                new UserResponseDTO(false, Collections.emptyList(), "No Blood Requests Found", 404) :
                new UserResponseDTO(true, requests, "Blood Requests Found", 200);
    }

    @Override
    public UserResponseDTO updateBloodRequest(ObjectId objectId, BloodRequestDTO dto) {
        return bloodRequestRepository.findById(objectId).map(bloodRequest -> {
            updateEntityFromDto(bloodRequest, dto);
            bloodRequestRepository.save(bloodRequest);
            return new UserResponseDTO(true, bloodRequest, "Blood Request updated successfully", 200);
        }).orElseGet(() -> new UserResponseDTO(false, null, "Blood Request not found", 404));
    }

    @Override
    public UserResponseDTO deleteBloodRequestById(ObjectId objectId) {
        if (bloodRequestRepository.existsById(objectId)) {
            bloodRequestRepository.deleteById(objectId);
            return new UserResponseDTO(true, null, "Blood request deleted successfully", 200);
        }
        return new UserResponseDTO(false, null, "Blood request not found", 404);
    }

    @Override
    public UserResponseDTO deleteAllBloodRequests() {
        bloodRequestRepository.deleteAll();
        return new UserResponseDTO(true, null, "All blood requests deleted successfully", 200);
    }

    @Override
    public UserResponseDTO getBloodRequestByIdAndMobile(ObjectId id, String mobileNumber) {
        return bloodRequestRepository.findByBloodRequestIdOrMobileNumber(id, mobileNumber)
                .map(request -> new UserResponseDTO(true, request, "Blood Request Found", 200))
                .orElseGet(() -> new UserResponseDTO(false, null, "Blood Request Not Found", 404));
    }

    @Override
    public BloodRequest findBloodRequestById(ObjectId id) {
        return bloodRequestRepository.findById(id).orElse(null);
    }



    private BloodRequest mapDTOtoEntity(BloodRequestDTO dto) {
        BloodRequest entity = new BloodRequest();
        entity.setPatientName(dto.getPatientName());
        entity.setPatientAge(dto.getPatientAge());
        entity.setBloodGroupNeeded(dto.getBloodGroupNeeded());
        entity.setDiseaseDetails(dto.getDiseaseDetails());
        entity.setHospitalName(dto.getHospitalName());
        entity.setHospitalAddress(dto.getHospitalAddress());
        entity.setRequesterName(dto.getRequesterName());
        entity.setRequesterContactNumber(dto.getRequesterContactNumber());
        entity.setRelationshipToPatient(dto.getRelationshipToPatient());
        entity.setNumberOfUnitsNeeded(dto.getNumberOfUnitsNeeded());
        entity.setPreferredDonationDate(dto.getPreferredDonationDate());
        entity.setBloodNeededTime(dto.getBloodNeededTime());
        entity.setReason(dto.getReason());
        entity.setCritical(dto.getCritical());
        entity.setConsent(dto.getConsent());
        entity.setAcceptedDonors(dto.getAcceptedDonors());

        // Compress Base64 before saving
        if (dto.getSupportingDocumentPath() != null && !dto.getSupportingDocumentPath().isBlank()) {
            entity.setSupportingDocumentPath(Base64CompressionUtil.compressBase64(dto.getSupportingDocumentPath()));
        }
        if (dto.getPatientSelfy() != null && !dto.getPatientSelfy().isBlank()) {
            entity.setPatientSelfy(Base64CompressionUtil.compressBase64(dto.getPatientSelfy()));
        }

        return entity;
    }

    private void updateEntityFromDto(BloodRequest entity, BloodRequestDTO dto) {
        if (dto.getPatientName() != null) entity.setPatientName(dto.getPatientName());
        if (dto.getPatientAge() != 0) entity.setPatientAge(dto.getPatientAge());
        if (dto.getBloodGroupNeeded() != null) entity.setBloodGroupNeeded(dto.getBloodGroupNeeded());
        if (dto.getDiseaseDetails() != null) entity.setDiseaseDetails(dto.getDiseaseDetails());
        if (dto.getHospitalName() != null) entity.setHospitalName(dto.getHospitalName());
        if (dto.getHospitalAddress() != null) entity.setHospitalAddress(dto.getHospitalAddress());
        if (dto.getRequesterName() != null) entity.setRequesterName(dto.getRequesterName());
        if (dto.getRequesterContactNumber() != null) entity.setRequesterContactNumber(dto.getRequesterContactNumber());
        if (dto.getRelationshipToPatient() != null) entity.setRelationshipToPatient(dto.getRelationshipToPatient());
        if (dto.getNumberOfUnitsNeeded() != 0) entity.setNumberOfUnitsNeeded(dto.getNumberOfUnitsNeeded());
        if (dto.getPreferredDonationDate() != null) entity.setPreferredDonationDate(dto.getPreferredDonationDate());
        if (dto.getBloodNeededTime() != null) entity.setBloodNeededTime(dto.getBloodNeededTime());
        if (dto.getReason() != null) entity.setReason(dto.getReason());
        if (dto.getCritical() != null) entity.setCritical(dto.getCritical());
        if (dto.getConsent() != null) entity.setConsent(dto.getConsent());
    }

//    private String encodeBase64(String value) {
//        return Base64.getEncoder().encodeToString(value.getBytes());
//    }

    private BloodRequestDTO mapEntityToDTO(BloodRequest bloodRequest) {
        BloodRequestDTO dto = new BloodRequestDTO();
        dto.setId(bloodRequest.getObjectid().toString()); // Convert ObjectId to String
        dto.setPatientName(bloodRequest.getPatientName());
        dto.setPatientAge(bloodRequest.getPatientAge());
        dto.setBloodGroupNeeded(bloodRequest.getBloodGroupNeeded());
        dto.setDiseaseDetails(bloodRequest.getDiseaseDetails());
        dto.setHospitalName(bloodRequest.getHospitalName());
        dto.setHospitalAddress(bloodRequest.getHospitalAddress());
        dto.setRequesterName(bloodRequest.getRequesterName());
        dto.setRequesterContactNumber(bloodRequest.getRequesterContactNumber());
        dto.setRelationshipToPatient(bloodRequest.getRelationshipToPatient());
        dto.setNumberOfUnitsNeeded(bloodRequest.getNumberOfUnitsNeeded());
        dto.setPreferredDonationDate(bloodRequest.getPreferredDonationDate());
        dto.setBloodNeededTime(bloodRequest.getBloodNeededTime());
        dto.setReason(bloodRequest.getReason());
        dto.setCritical(bloodRequest.getCritical());
        dto.setConsent(bloodRequest.isConsent());
        dto.setAcceptedDonors(bloodRequest.getAcceptedDonors());

        // Decompress Base64 before sending
        if (bloodRequest.getSupportingDocumentPath() != null) {
            dto.setSupportingDocumentPath(Base64CompressionUtil.decompressBase64(bloodRequest.getSupportingDocumentPath()));
        }
        if (bloodRequest.getPatientSelfy() != null) {
            dto.setPatientSelfy(Base64CompressionUtil.decompressBase64(bloodRequest.getPatientSelfy()));
        }

        return dto;
    }

//-------------------------Thanks message and Adding reward Points points to Donors-----------------------------------------------------
    @Override
    public RewardResponseDTO addRewardPoints(String donorId, String notificationId) {
        RewardResponseDTO response = new RewardResponseDTO();

        Optional<User> donorOpt = userRepository.findById(new ObjectId(donorId));
        if (donorOpt.isEmpty()) {
            response.setMessage("Donor not found");
            response.setStatus(HttpStatus.NOT_FOUND.value());
            return response;
        }

        Optional<Notification> notificationOpt = notificationRepository.findById(notificationId);
        if (notificationOpt.isEmpty()) {
            response.setMessage("Notification not found");
            response.setStatus(HttpStatus.NOT_FOUND.value());
            return response;
        }

        Notification requestNotification = notificationOpt.get();

        // ✅ Ensure donor completed donation before adding reward points
        boolean isDonorAccepted = requestNotification.getRequesterDetails().getAcceptedDonors().stream()
                .anyMatch(acceptance -> acceptance.getDonorId().equals(donorId) && acceptance.isBloodDonationStatus());

        if (!isDonorAccepted) {
            response.setMessage("Donor has not completed donation or is not linked to this request.");
            response.setStatus(HttpStatus.BAD_REQUEST.value());
            return response;
        }

        // ✅ Update Reward Points for Donor
        User donor = donorOpt.get();
        int rewardPoints = donor.getRewardPoints() + 200; // Assume each donation gives 200 points
        donor.setRewardPoints(rewardPoints);
        donor.setBloodDonationThanksMessage(true);
        userRepository.save(donor);

        // ✅ Update Thanks Message in DonorDetails in Request Notification
        if (requestNotification.getDonorDetails() != null &&
            requestNotification.getDonorDetails().getId().equals(donorId)) {
            requestNotification.getDonorDetails().setBloodDonationThanksMessage(true);
        }

        // ✅ Update acceptedDonors in Request Notification
        if (requestNotification.getRequesterDetails() != null &&
            requestNotification.getRequesterDetails().getAcceptedDonors() != null) {
            for (var acceptance : requestNotification.getRequesterDetails().getAcceptedDonors()) {
                if (acceptance.getDonorId().equals(donorId)) {
                    acceptance.setBloodDonationThanksMessage(true);
                    break;
                }
            }
        }

        // ✅ Save the updated Request Notification
        notificationRepository.save(requestNotification);

        // ✅ Update DONOR_ACCEPTED notification
        List<Notification> acceptedNotifications = notificationRepository.findByDonorIdAndType(donorId, "DONOR_ACCEPTED");

        if (!acceptedNotifications.isEmpty()) {
            for (Notification acceptedNotification : acceptedNotifications) {
                if (acceptedNotification.getDonorDetails() != null &&
                    acceptedNotification.getDonorDetails().getId().equals(donorId)) {

                    acceptedNotification.getDonorDetails().setBloodDonationThanksMessage(true);
                    notificationRepository.save(acceptedNotification);
                }
            }
        }

        // ✅ Update BloodRequest Entity
        Optional<BloodRequest> bloodRequestOpt = bloodRequestRepository.findById(new ObjectId(requestNotification.getRequesterDetails().getId()));
        if (bloodRequestOpt.isPresent()) {
            BloodRequest bloodRequest = bloodRequestOpt.get();

            for (var acceptedDonor : bloodRequest.getAcceptedDonors()) {
                if (acceptedDonor.getDonorId().equals(donorId)) {
                    acceptedDonor.setBloodDonationThanksMessage(true);
                    break;
                }
            }

            // ✅ Save the updated BloodRequest
            bloodRequestRepository.save(bloodRequest);
        }

        response.setSuccess(true);
        response.setRewardPoints(rewardPoints);
        response.setBloodDonationThanksMessage(donor.isBloodDonationThanksMessage());
        response.setMessage("Reward points added successfully and thank you message updated in notifications and blood request!");
        response.setStatus(HttpStatus.OK.value());

        return response;
    }

}