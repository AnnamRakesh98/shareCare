package com.sharecare.services;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sharecare.dto.MedicineRequestDTO;
import com.sharecare.dto.UserResponseDTO;
import com.sharecare.entity.MedicineRequest;
import com.sharecare.entity.enumclass.RequestStatus;
import com.sharecare.repository.MedicineRequestRepository;

@Service
public class MedicineRequestServiceImpl implements MedicineRequestService {

	@Autowired
	private MedicineRequestRepository medicineRequestRepository;

//..................................RequestMedicine.............................................................................
	@Override
	public UserResponseDTO createRequest(MedicineRequestDTO dto) {
		if ((dto.getMedicineName() == null || dto.getMedicineName().isEmpty())
				&& (dto.getHealthCondition() == null || dto.getHealthCondition().isEmpty())) {
			return buildErrorResponse("Either medicine name or health condition must be provided", 400);
		}

		try {
			MedicineRequest medicineRequest = mapToEntity(dto);
			MedicineRequest savedRequest = medicineRequestRepository.save(medicineRequest);

			return buildSuccessResponse(savedRequest, "Medicine request created successfully", 201);
		} catch (Exception e) {
			return buildErrorResponse("Error creating medicine request: " + e.getMessage(), 500);
		}
	}

	// Helper: Map DTO to Entity
	private MedicineRequest mapToEntity(MedicineRequestDTO dto) {
		MedicineRequest request = new MedicineRequest();
		request.setMedicineName(dto.getMedicineName());
		request.setHealthCondition(dto.getHealthCondition());
		request.setDescription(dto.getDescription());
		request.setStatus(RequestStatus.PENDING);
		request.setCreatedDate(LocalDateTime.now());
		return request;
	}

	// Helper: Build success response
	private UserResponseDTO buildSuccessResponse(Object data, String message, int status) {
		return new UserResponseDTO(true, data, message, status);
	}

	// Helper: Build error response
	private UserResponseDTO buildErrorResponse(String message, int status) {
		return new UserResponseDTO(false, null, message, status);
	}

//    .........................Get All requested Medicine.....................................................................
	@Override
	public UserResponseDTO getAllRequestedMedicine() {
		try {
			List<MedicineRequest> requests = medicineRequestRepository.findAll();
			if (requests.isEmpty()) {
				return new UserResponseDTO(false, null, "Data not found", 404);
			}
			return new UserResponseDTO(true, requests, "MedicineRequest is retrive successfully", 200);
		} catch (Exception e) {
			// Handle unexpected exceptions and return an error response
			return new UserResponseDTO(false, null, "Error retrieving admins: " + e.getMessage(), 500);
		}

	}

//............................Get RequestMedicineById............................................................................
	@Override
	public UserResponseDTO getRequestMedicineById(ObjectId objcetId) {
		Optional<MedicineRequest> requestedMedicine = medicineRequestRepository.findById(objcetId);
		if (requestedMedicine.isPresent()) {
			return new UserResponseDTO(true, requestedMedicine, "MedicineRequest is retrive successfully", 200);
		}
		return new UserResponseDTO(false, null, "Data not found", 404);
	}
//.............................. Delete requested medicineById ...................................................................
	@Override
	public UserResponseDTO deleteRequestMedicineById(ObjectId objcetId) {
    if(!medicineRequestRepository.existsById(objcetId)) {
    	return new UserResponseDTO(false, null, "Data not found", 404);
    }
		medicineRequestRepository.deleteById(objcetId);
		return new UserResponseDTO(true, null, "Medicine request deleted successfully", 200);
	}
//.......................Delete all Medicine Requests ...........................................................................
	public UserResponseDTO deleteAllMedicineRequests() {
		long count =medicineRequestRepository.count();
		if(count==0) {
			return new UserResponseDTO(false, null," No medicine requests found to delete", 404);	
		}
		 medicineRequestRepository.deleteAll();
		 return new UserResponseDTO(true, null, "All Medicine request are deleted successfully", 200);
	}
}