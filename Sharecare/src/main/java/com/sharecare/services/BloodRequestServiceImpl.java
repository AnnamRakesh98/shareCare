package com.sharecare.services;

import java.util.Base64;
import java.util.List;
import java.util.Optional;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sharecare.dto.BloodRequestDTO;
import com.sharecare.dto.UserResponseDTO;
import com.sharecare.entity.BloodRequest;
import com.sharecare.repository.BloodRequestRepository;

@Service
public class BloodRequestServiceImpl implements BloodRequestService {

    @Autowired
    private BloodRequestRepository bloodRequestRepository;

    @Override
    public UserResponseDTO createBloodRequest(BloodRequestDTO dto) {
        BloodRequest bloodRequest = mapDTOtoEntity(dto);
        bloodRequest = bloodRequestRepository.save(bloodRequest);
        return new UserResponseDTO(true, bloodRequest, "Blood request created successfully", 201);
    }

    @Override
    public UserResponseDTO getAllBloodRequest() {
        List<BloodRequest> bloodRequests = bloodRequestRepository.findAll();
        if (bloodRequests.isEmpty()) {
            return new UserResponseDTO(false, null, "No blood request found", 400);
        }
        return new UserResponseDTO(true, bloodRequests, "Blood requests retrieved successfully", 200);
    }

    @Override
    public UserResponseDTO getBloodRequestById(ObjectId objectId) {
        Optional<BloodRequest> bloodRequest = bloodRequestRepository.findById(objectId);
        if (bloodRequest.isPresent()) {
            return new UserResponseDTO(true, bloodRequest.get(), "Blood Request Found", 200);
        }
        return new UserResponseDTO(false, null, "Blood Request Not Found", 404);
    }

    @Override
    public UserResponseDTO updateBloodRequest(ObjectId objectId, BloodRequestDTO dto) {
        Optional<BloodRequest> optionalBloodRequest = bloodRequestRepository.findById(objectId);
        if (optionalBloodRequest.isPresent()) {
            BloodRequest bloodRequest = optionalBloodRequest.get();
            updateEntityFromDto(bloodRequest, dto);
            bloodRequestRepository.save(bloodRequest);
            return new UserResponseDTO(true, bloodRequest, "Blood Request updated successfully", 200);
        }
        return new UserResponseDTO(false, null, "Blood Request not found", 404);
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

    private BloodRequest mapDTOtoEntity(BloodRequestDTO dto) {
        BloodRequest entity = new BloodRequest();
        entity.setPatientName(dto.getPatientName());
        entity.setPatientAge(dto.getPatientAge());
        entity.setBloodGroupNeeded(dto.getBloodGroupNeeded());
        entity.setDiseaseDetails(dto.getDiseaseDetails());
        entity.setSufferingSince(dto.getSufferingSince());
        entity.setPatientMedicalHistory(dto.getPatientMedicalHistory());
        entity.setHospitalName(dto.getHospitalName());
        entity.setHospitalAddress(dto.getHospitalAddress());
        entity.setHospitalContactNumber(dto.getHospitalContactNumber());
        entity.setDoctorName(dto.getDoctorName());
        entity.setRequesterName(dto.getRequesterName());
        entity.setRequesterContactNumber(dto.getRequesterContactNumber());
        entity.setRelationshipToPatient(dto.getRelationshipToPatient());
        entity.setNumberOfUnitsNeeded(dto.getNumberOfUnitsNeeded());
        entity.setDateToDonate(dto.getDateToDonate());
        entity.setPreferredDonationDate(dto.getPreferredDonationDate());
        entity.setAdditionalDetails(dto.getAdditionalDetails());
        entity.setRemarksInstructionsForDonors(dto.getRemarksInstructionsForDonors());
        entity.setConsent(dto.getConsent());

        // Encode the supportingDocumentPath field
        if (dto.getSupportingDocumentPath() != null && !dto.getSupportingDocumentPath().isBlank()) {
            entity.setSupportingDocumentPath(encodeBase64(dto.getSupportingDocumentPath()));
        }
        return entity;
    }

    private void updateEntityFromDto(BloodRequest entity, BloodRequestDTO dto) {
        if (dto.getPatientName() != null) entity.setPatientName(dto.getPatientName());
        if (dto.getPatientAge() != 0) entity.setPatientAge(dto.getPatientAge());
        if (dto.getBloodGroupNeeded() != null) entity.setBloodGroupNeeded(dto.getBloodGroupNeeded());
        if (dto.getDiseaseDetails() != null) entity.setDiseaseDetails(dto.getDiseaseDetails());
        if (dto.getSufferingSince() != null) entity.setSufferingSince(dto.getSufferingSince());
        if (dto.getPatientMedicalHistory() != null) entity.setPatientMedicalHistory(dto.getPatientMedicalHistory());
        if (dto.getHospitalName() != null) entity.setHospitalName(dto.getHospitalName());
        if (dto.getHospitalAddress() != null) entity.setHospitalAddress(dto.getHospitalAddress());
        if (dto.getHospitalContactNumber() != null) entity.setHospitalContactNumber(dto.getHospitalContactNumber());
        if (dto.getDoctorName() != null) entity.setDoctorName(dto.getDoctorName());
        if (dto.getRequesterName() != null) entity.setRequesterName(dto.getRequesterName());
        if (dto.getRequesterContactNumber() != null) entity.setRequesterContactNumber(dto.getRequesterContactNumber());
        if (dto.getRelationshipToPatient() != null) entity.setRelationshipToPatient(dto.getRelationshipToPatient());
        if (dto.getNumberOfUnitsNeeded() != 0) entity.setNumberOfUnitsNeeded(dto.getNumberOfUnitsNeeded());
        if (dto.getDateToDonate() != null) entity.setDateToDonate(dto.getDateToDonate());
        if (dto.getPreferredDonationDate() != null) entity.setPreferredDonationDate(dto.getPreferredDonationDate());
        if (dto.getAdditionalDetails() != null) entity.setAdditionalDetails(dto.getAdditionalDetails());
        if (dto.getRemarksInstructionsForDonors() != null) entity.setRemarksInstructionsForDonors(dto.getRemarksInstructionsForDonors());
        if (dto.getConsent() != null) entity.setConsent(dto.getConsent());

        // Encode the supportingDocumentPath field
        if (dto.getSupportingDocumentPath() != null && !dto.getSupportingDocumentPath().isBlank()) {
            entity.setSupportingDocumentPath(encodeBase64(dto.getSupportingDocumentPath()));
        }
    }

    private String encodeBase64(String value) {
        return Base64.getEncoder().encodeToString(value.getBytes());
    }
}
