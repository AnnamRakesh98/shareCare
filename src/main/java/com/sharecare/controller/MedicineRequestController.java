package com.sharecare.controller;
import static com.sharecare.utils.ShareCareUtils.MEDICINEREQUEST;
import static com.sharecare.utils.ShareCareUtils.REQUEST_MEDICINE;
import static com.sharecare.utils.ShareCareUtils.GET_ALL_REQUEST_MEDICINE;
import static com.sharecare.utils.ShareCareUtils.GET_REQUEST_MEDICINE_BY_ID;
import static com.sharecare.utils.ShareCareUtils.DELETE_REQUEST_MEDICINE_BY_ID;
import static com.sharecare.utils.ShareCareUtils.DELETE_ALL_REQUEST_MEDICINE;


import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sharecare.dto.MedicineRequestDTO;
import com.sharecare.dto.UserResponseDTO;
import com.sharecare.services.MedicineRequestService;

import jakarta.validation.Valid;

@RestController
@RequestMapping(value = MEDICINEREQUEST)
public class MedicineRequestController {

	@Autowired
	private MedicineRequestService medicineRequestService;

//...........................Reciver Request medicine..............................................
	@PostMapping(value = REQUEST_MEDICINE)
	public ResponseEntity<UserResponseDTO> createRequest(@Valid @RequestBody MedicineRequestDTO medicineRequestDTO,
			BindingResult result) {

		// Check for validation errors
		if (result.hasErrors()) {
			String errorMessage = result.getFieldError().getDefaultMessage();
			return ResponseEntity.badRequest().body(new UserResponseDTO(false, null, errorMessage, 400));
		}

		// Call service to handle the request
		UserResponseDTO response = medicineRequestService.createRequest(medicineRequestDTO);

		// Return response with appropriate HTTP status
		return ResponseEntity.status(response.getStatus()).body(response);
	}

//	..................................Get all Requested Medicine...........................................
	@GetMapping(value = GET_ALL_REQUEST_MEDICINE)
	public ResponseEntity<UserResponseDTO> getAllRequestedMedicince() {
		UserResponseDTO response = medicineRequestService.getAllRequestedMedicine();
//		HttpStatus status=response.isSucess()?HttpStatus.OK:HttpStatus.NOT_FOUND;
		return ResponseEntity.status(response.getStatus()).body(response);
	}

//..........................Get Request MedicineById.........................................................
	@GetMapping(value = GET_REQUEST_MEDICINE_BY_ID)
	public ResponseEntity<UserResponseDTO> getRequestMedicineById(@PathVariable("id") String id) {
		ObjectId objcetId = new ObjectId(id);
		UserResponseDTO response = medicineRequestService.getRequestMedicineById(objcetId);
		return ResponseEntity.status(response.getStatus()).body(response);
	}
//	........................ Delete RequestMedicine ..........................................................
	@DeleteMapping(value=DELETE_REQUEST_MEDICINE_BY_ID)
	public ResponseEntity<UserResponseDTO> deletMedicinceRequestById(@PathVariable("id") String id){
		ObjectId objcetId=new ObjectId(id);
		UserResponseDTO medicineRequsetResponse = medicineRequestService.deleteRequestMedicineById(objcetId);
		return ResponseEntity.status(medicineRequsetResponse.getStatus()).body(medicineRequsetResponse);
	}
//	........................ Delete all Medicine Requests ..........................................................
	@DeleteMapping(value=DELETE_ALL_REQUEST_MEDICINE)
	public ResponseEntity<UserResponseDTO> deleteAllRequestedMedicine(){
		UserResponseDTO response=medicineRequestService.deleteAllMedicineRequests();
		return ResponseEntity.status(response.getStatus()).body(response);
	}
}
