package com.sharecare.controller;

import static com.sharecare.utils.ShareCareUtils.ADDING_REWARD_POINTS_TO_DONOR;
import static com.sharecare.utils.ShareCareUtils.BLOOD_REQUEST;
import static com.sharecare.utils.ShareCareUtils.CREATE_BLOOD_REQUEST;
import static com.sharecare.utils.ShareCareUtils.DELETE_ALL_BLOOD_REQUESTS;
import static com.sharecare.utils.ShareCareUtils.DELETE_BLOOD_REQUEST_BY_ID;
import static com.sharecare.utils.ShareCareUtils.GET_ALL_BLOOD_REQUESTS;
import static com.sharecare.utils.ShareCareUtils.GET_BLOOD_REQUEST_BY_ID_AND_MOBILENUMBER;
import static com.sharecare.utils.ShareCareUtils.GET_BLOOD_REQUEST_BY_MOBILENUMBER;
import static com.sharecare.utils.ShareCareUtils.UPDATE_BLOOD_REQUEST;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sharecare.dto.BloodRequestDTO;
import com.sharecare.dto.RewardResponseDTO;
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
	public ResponseEntity<UserResponseDTO> createBloodRequest(@Valid @RequestBody BloodRequestDTO dto,
			@PathVariable String mobileNumber) {

		UserResponseDTO response = bloodRequestService.createBloodRequest(dto, mobileNumber);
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
	@GetMapping(GET_BLOOD_REQUEST_BY_MOBILENUMBER )
	public ResponseEntity<UserResponseDTO> getBloodRequestsByMobileNumber(@PathVariable String mobileNumber) {
	    UserResponseDTO response = bloodRequestService.getBloodRequestsByMobileNumber(mobileNumber);
	    return ResponseEntity.status(response.getStatus()).body(response);
	}

	/**
	 * Retrieve a blood request by both ID and mobile number.
	 *
	 * @param id           ObjectId of the blood request.
	 * @param mobileNumber Mobile number associated with the blood request.
	 * @return ResponseEntity with UserResponseDTO.
	 */
	@GetMapping(value = GET_BLOOD_REQUEST_BY_ID_AND_MOBILENUMBER)
	public ResponseEntity<UserResponseDTO> getBloodRequestByIdAndMobile(@PathVariable ObjectId id,
			@PathVariable String mobileNumber) {
		UserResponseDTO response = bloodRequestService.getBloodRequestByIdAndMobile(id, mobileNumber);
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
	public ResponseEntity<UserResponseDTO> updateBloodRequest(@PathVariable ObjectId id,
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
	
//------------------------------------Send thanks Message and Reward points---------------------------------------------------------


	    @PostMapping(value=ADDING_REWARD_POINTS_TO_DONOR)
	    public ResponseEntity<RewardResponseDTO> addRewardPoints(
	            @PathVariable String donorId, 
	            @PathVariable String notificationId) {

	        RewardResponseDTO response = bloodRequestService.addRewardPoints(donorId, notificationId);
	        return ResponseEntity.status(response.getStatus()).body(response);
	    }


}