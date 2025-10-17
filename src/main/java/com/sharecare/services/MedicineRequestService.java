package com.sharecare.services;

import org.bson.types.ObjectId;
import org.springframework.stereotype.Service;

import com.sharecare.dto.MedicineRequestDTO;
import com.sharecare.dto.UserResponseDTO;

@Service
public interface MedicineRequestService {

	UserResponseDTO createRequest(MedicineRequestDTO dto);

	UserResponseDTO getAllRequestedMedicine();

	UserResponseDTO getRequestMedicineById(ObjectId objcetId);

	UserResponseDTO deleteRequestMedicineById(ObjectId objcetId);

	UserResponseDTO deleteAllMedicineRequests();
}
