package com.sharecare.controller;

import static com.sharecare.utils.ShareCareUtils.*;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.sharecare.dto.BloodRequestDTO;
import com.sharecare.dto.UserResponseDTO;
import com.sharecare.services.BloodRequestService;

import jakarta.validation.Valid;

@RestController
@RequestMapping(value = BLOOD_REQUEST)
@Validated // Enables method-level validation
public class BloodRequestController {

    @Autowired
    private BloodRequestService bloodRequestService;

    /**
     * Create a new blood request.
     *
     * @param dto BloodRequestDTO object containing blood request details.
     * @return ResponseEntity with UserResponseDTO.
     */
    @PostMapping(value = CREATE_BLOOD_REQUEST)
    public ResponseEntity<UserResponseDTO> createBloodRequest(@Valid @RequestBody BloodRequestDTO dto) {
        UserResponseDTO response = bloodRequestService.createBloodRequest(dto);
        return ResponseEntity.status(response.getStatus()).body(response);
    }

    /**
     * Retrieve all blood requests.
     *
     * @return ResponseEntity with UserResponseDTO.
     */
    @GetMapping(value = GET_ALL_BLOOD_REQUESTS)
    public ResponseEntity<UserResponseDTO> getAllBloodRequest() {
        UserResponseDTO response = bloodRequestService.getAllBloodRequest();
        return ResponseEntity.status(response.getStatus()).body(response);
    }

    /**
     * Retrieve a blood request by ID.
     *
     * @param id ObjectId of the blood request.
     * @return ResponseEntity with UserResponseDTO.
     */
    @GetMapping(value = GET_BLOOD_REQUEST_BY_ID)
    public ResponseEntity<UserResponseDTO> getBloodRequestById(@PathVariable ObjectId id) {
        UserResponseDTO response = bloodRequestService.getBloodRequestById(id);
        return ResponseEntity.status(response.getStatus()).body(response);
    }

    /**
     * Update a blood request by ID.
     *
     * @param id  ObjectId of the blood request.
     * @param dto BloodRequestDTO object containing updated details.
     * @return ResponseEntity with UserResponseDTO.
     */
    @PutMapping(value = UPDATE_BLOOD_REQUEST)
    public ResponseEntity<UserResponseDTO> updateBloodRequest(
            @PathVariable("id") ObjectId id,
            @Valid @RequestBody BloodRequestDTO dto) {
        UserResponseDTO response = bloodRequestService.updateBloodRequest(id, dto);
        return ResponseEntity.status(response.getStatus()).body(response);
    }

    /**
     * Delete a blood request by ID.
     *
     * @param id ObjectId of the blood request.
     * @return ResponseEntity with UserResponseDTO.
     */
    @DeleteMapping(value = DELETE_BLOOD_REQUEST_BY_ID)
    public ResponseEntity<UserResponseDTO> deleteBloodRequestById(@PathVariable ObjectId id) {
        UserResponseDTO response = bloodRequestService.deleteBloodRequestById(id);
        return ResponseEntity.status(response.getStatus()).body(response);
    }

    /**
     * Delete all blood requests.
     *
     * @return ResponseEntity with UserResponseDTO.
     */
    @DeleteMapping(value = DELETE_ALL_BLOOD_REQUESTS)
    public ResponseEntity<UserResponseDTO> deleteAllBloodRequest() {
        UserResponseDTO response = bloodRequestService.deleteAllBloodRequests();
        return ResponseEntity.status(response.getStatus()).body(response);
    }
}
