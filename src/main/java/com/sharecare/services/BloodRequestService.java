package com.sharecare.services;

import java.util.List;

import org.bson.types.ObjectId;
import org.springframework.stereotype.Service;

import com.sharecare.dto.BloodRequestDTO;
import com.sharecare.dto.RewardResponseDTO;
import com.sharecare.dto.UserResponseDTO;
import com.sharecare.entity.BloodRequest;

@Service

public interface BloodRequestService {
  

	  /**
     * Creates a new blood request and notifies eligible donors.
     * @param dto Blood request data transfer object
     * @param mobileNumber Requester's mobile number
     * @return UserResponseDTO containing request details and status
     */
    UserResponseDTO createBloodRequest(BloodRequestDTO dto, String mobileNumber);

    /**
     * Retrieves all blood requests.
     * @return UserResponseDTO containing a list of all blood requests
     */
    UserResponseDTO getAllBloodRequest();

    /**
     * Updates an existing blood request.
     * @param objectId Blood request ID
     * @param dto Updated blood request data
     * @return UserResponseDTO containing updated request details and status
     */
    UserResponseDTO updateBloodRequest(ObjectId objectId, BloodRequestDTO dto);

    /**
     * Deletes a blood request by ID.
     * @param objectId Blood request ID
     * @return UserResponseDTO indicating success or failure
     */
    UserResponseDTO deleteBloodRequestById(ObjectId objectId);

    /**
     * Deletes all blood requests.
     * @return UserResponseDTO indicating success or failure
     */
    UserResponseDTO deleteAllBloodRequests();

    /**
     * Retrieves a blood request by its ID and requester's mobile number.
     * @param id Blood request ID
     * @param mobileNumber Requester's mobile number
     * @return UserResponseDTO containing request details
     */
    UserResponseDTO getBloodRequestByIdAndMobile(ObjectId id, String mobileNumber);

    /**
     * Retrieves blood requests based on the requester's mobile number.
     * @param mobileNumber Requester's mobile number
     * @return UserResponseDTO containing a list of matching blood requests
     */
    UserResponseDTO getBloodRequestsByMobileNumber(String mobileNumber);
    BloodRequest findBloodRequestById(ObjectId id);

	RewardResponseDTO addRewardPoints(String donorId, String notificationId);

//	 UserResponseDTO createBloodRequest(BloodRequestDTO dto, String mobileNumber);
//
//	 UserResponseDTO getAllBloodRequest();
//	 
////	 UserResponseDTO getBloodRequestById(ObjectId objectId);
//	 
//	 UserResponseDTO updateBloodRequest(ObjectId objectId, BloodRequestDTO dto);
//
//	 UserResponseDTO deleteBloodRequestById(ObjectId objectId);   
//  
//	 UserResponseDTO deleteAllBloodRequests();
//
//	 UserResponseDTO getBloodRequestByIdAndMobile(ObjectId id, String mobileNumber);
	
	 
//	  UserResponseDTO checkDonorEligibility(String requestId, List<BloodRequestDTO> bloodRequestDTOs);

	

//	UserResponseDTO getBloodRequestsByMobileNumber(String mobileNumber);
	

}