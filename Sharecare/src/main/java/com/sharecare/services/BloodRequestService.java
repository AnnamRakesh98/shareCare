package com.sharecare.services;

import org.bson.types.ObjectId;
import org.springframework.stereotype.Service;

import com.sharecare.dto.BloodRequestDTO;
import com.sharecare.dto.UserResponseDTO;

@Service

public interface BloodRequestService {
  
	 UserResponseDTO createBloodRequest(BloodRequestDTO dto);
	 
	 UserResponseDTO getAllBloodRequest();
	 
	 UserResponseDTO getBloodRequestById(ObjectId objectId);
	 
	 UserResponseDTO updateBloodRequest(ObjectId objectId, BloodRequestDTO dto);

	 UserResponseDTO deleteBloodRequestById(ObjectId objectId);   
   
	 UserResponseDTO deleteAllBloodRequests();

}