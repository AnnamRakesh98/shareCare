package com.sharecare.controller;

import static com.sharecare.utils.ShareCareUtils.*;

import org.bson.types.ObjectId;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.sharecare.dto.BloodDonationDTO;
import com.sharecare.dto.ResponseDTOforAll;
import com.sharecare.services.BloodDonationService;

import jakarta.validation.Valid;

@RestController
@RequestMapping(value = BLOOD_DONATION)
public class BloodDonationController {

    private final BloodDonationService bloodDonationService;

    public BloodDonationController(BloodDonationService bloodDonationService) {
        this.bloodDonationService = bloodDonationService;
    }

    // 1. Add Blood Donation Donor Details
    @PostMapping(value = BLOOD_DONATION_ADD_DONOR)
    public ResponseEntity<ResponseDTOforAll> addDonorDetails(
            @Valid @RequestBody BloodDonationDTO bloodDonationDTO, 
            BindingResult bindingResult) {
        ResponseDTOforAll response = bloodDonationService.addDonorDetails(bloodDonationDTO, bindingResult);
        return ResponseEntity.status(response.getStatus()).body(response);
    }

    // 2. Get Blood Donation Donor By ID
    @GetMapping(value = GET_DONOR_BY_ID_BLOOD_DONATION )
    public ResponseEntity<ResponseDTOforAll> getDonorById(@PathVariable String id) {
        ObjectId objectId;
        try {
            objectId = new ObjectId(id);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(new ResponseDTOforAll(false, null, "Invalid ID format", 400));
        }

        ResponseDTOforAll response = bloodDonationService.getDonorById(objectId);
        return ResponseEntity.status(response.getStatus()).body(response);
    }

    // 3. Get All Blood Donation Donors
    @GetMapping(value = GET_ALL_DONORS_BLOOD_DONATION)
    public ResponseEntity<ResponseDTOforAll> getAllDonors() {
        ResponseDTOforAll response = bloodDonationService.getAllDonors();
        return ResponseEntity.status(response.getStatus()).body(response);
    }

    // 4. Delete Blood Donation Donor By ID
    @DeleteMapping(value = DELETE_DONOR_BY_ID_BLOOD_DONATION )
    public ResponseEntity<ResponseDTOforAll> deleteDonorById(@PathVariable String id) {
        ObjectId objectId;
        try {
            objectId = new ObjectId(id);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(new ResponseDTOforAll(false, null, "Invalid ID format", 400));
        }

        ResponseDTOforAll response = bloodDonationService.deleteDonorById(objectId);
        return ResponseEntity.status(response.getStatus()).body(response);
    }

    // 5. Update Blood Donation Donor By ID
    @PutMapping(value = UPDATE_DONOR_BLOOD_DONATION )
    public ResponseEntity<ResponseDTOforAll> updateDonorById(
            @PathVariable String id, 
            @Valid @RequestBody BloodDonationDTO bloodDonationDTO,
            BindingResult bindingResult) {

        ObjectId objectId;
        try {
            objectId = new ObjectId(id);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(new ResponseDTOforAll(false, null, "Invalid ID format", 400));
        }

        if (bindingResult.hasErrors()) {
            String errorMessage = bindingResult.getAllErrors().stream()
                    .map(error -> error.getDefaultMessage())
                    .reduce("", (msg1, msg2) -> msg1 + "\n" + msg2);
            return ResponseEntity.badRequest().body(new ResponseDTOforAll(false, null, errorMessage.trim(), 400));
        }

        ResponseDTOforAll response = bloodDonationService.updateDonorById(objectId, bloodDonationDTO);
        return ResponseEntity.status(response.getStatus()).body(response);
}
}