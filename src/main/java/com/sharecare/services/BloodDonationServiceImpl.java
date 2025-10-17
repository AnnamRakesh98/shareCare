package com.sharecare.services;

import java.util.List;
import java.util.Optional;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;

import com.sharecare.dto.BloodDonationDTO;
import com.sharecare.dto.ResponseDTOforAll;
import com.sharecare.entity.BloodDonation;
import com.sharecare.repository.BloodDonationRepository;

import jakarta.validation.Valid;

@Service
public class BloodDonationServiceImpl implements BloodDonationService {
@Autowired
    private final BloodDonationRepository bloodDonationRepository;

    public BloodDonationServiceImpl(BloodDonationRepository bloodDonationRepository) {
        this.bloodDonationRepository = bloodDonationRepository;
    }

    @Override
    public ResponseDTOforAll addDonorDetails(@Valid BloodDonationDTO dto, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            String errorMessage = bindingResult.getAllErrors().stream()
                    .map(ObjectError::getDefaultMessage)
                    .reduce("", (msg1, msg2) -> msg1 + "\n" + msg2).trim();
            return new ResponseDTOforAll(false, null, errorMessage, 400);
        }

        BloodDonation savedDonor = bloodDonationRepository.save(mapToEntity(dto));
        return new ResponseDTOforAll(true, savedDonor, "Donor details added successfully.", 201);
    }

    @Override
    public ResponseDTOforAll getDonorById(ObjectId id) {
        return bloodDonationRepository.findById(id)
                .map(donor -> new ResponseDTOforAll(true, donor, "Donor retrieved successfully.", HttpStatus.OK.value()))
                .orElse(new ResponseDTOforAll(false, null, "Donor not found.", HttpStatus.NOT_FOUND.value()));
    }

    @Override
    public ResponseDTOforAll getAllDonors() {
        List<BloodDonation> donors = bloodDonationRepository.findAll();
        return new ResponseDTOforAll(true, donors, "Donors retrieved successfully.", HttpStatus.OK.value());
    }

    @Override
    public ResponseDTOforAll deleteDonorById(ObjectId id) {
        return bloodDonationRepository.findById(id)
                .map(donor -> {
                    bloodDonationRepository.deleteById(id);
                    return new ResponseDTOforAll(true, null, "Donor deleted successfully.", HttpStatus.OK.value());
                })
                .orElse(new ResponseDTOforAll(false, null, "Donor not found.", HttpStatus.NOT_FOUND.value()));
    }

    @Override
    public ResponseDTOforAll updateDonorById(ObjectId id, BloodDonationDTO dto) {
        Optional<BloodDonation> existingDonorOpt = bloodDonationRepository.findById(id);
        if (existingDonorOpt.isEmpty()) {
            return new ResponseDTOforAll(false, null, "Donor not found.", HttpStatus.NOT_FOUND.value());
        }

        BloodDonation existingDonor = existingDonorOpt.get();
        
        // Update only the provided fields
        existingDonor.setDonorName(dto.getDonorName());
        existingDonor.setMobileNumber(Long.parseLong(dto.getMobileNumber()));
        existingDonor.setBloodGroup(dto.getBloodGroup());
        existingDonor.setAge(dto.getAge());
        existingDonor.setGender(dto.getGender());
        existingDonor.setWeight(dto.getWeight());
        existingDonor.setAddress(dto.getAddress());
        existingDonor.setLatitude(dto.getLatitude());
        existingDonor.setLongitude(dto.getLongitude());
        existingDonor.setTattoo(dto.getTattoo());
        existingDonor.setHivStatus(dto.getHivStatus());
        existingDonor.setDonorStatus(dto.getDonorStatus());
        existingDonor.setLastDonationDate(dto.getLastDonationDate());
        existingDonor.setConsentGiven(dto.getConsentGiven());

        BloodDonation updatedDonor = bloodDonationRepository.save(existingDonor);
        return new ResponseDTOforAll(true, updatedDonor, "Donor details updated successfully.", HttpStatus.OK.value());
    }

    private BloodDonation mapToEntity(BloodDonationDTO dto) {
        return new BloodDonation(null, dto.getDonorName(), Long.parseLong(dto.getMobileNumber()), 
            dto.getBloodGroup(), dto.getAge(), dto.getGender(), dto.getWeight(), dto.getAddress(), 
            dto.getLatitude(), dto.getLongitude(), dto.getTattoo(), dto.getHivStatus(), 
            dto.getDonorStatus(), dto.getLastDonationDate(), dto.getConsentGiven());
}
}