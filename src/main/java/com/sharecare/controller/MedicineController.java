package com.sharecare.controller;

import static com.sharecare.utils.ShareCareUtils.ADD_MEDICINE;
import static com.sharecare.utils.ShareCareUtils.DELETE_MEDICINE;
import static com.sharecare.utils.ShareCareUtils.DROPDOWN_MEDICINE;
import static com.sharecare.utils.ShareCareUtils.MEDICINE;
import static com.sharecare.utils.ShareCareUtils.UPATE_MEDICINE;
import static com.sharecare.utils.ShareCareUtils.GET_ALL_MEDICINE;
import static com.sharecare.utils.ShareCareUtils.GET_MEDICINE_BY_ID;

import java.util.List;
import java.util.Map;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sharecare.dto.AdminResponseDTO;
import com.sharecare.dto.MedicineDTO;
import com.sharecare.entity.enumclass.Category;
import com.sharecare.entity.enumclass.DosageForm;
import com.sharecare.services.MedicineService;


import jakarta.validation.Valid;

@RestController
@RequestMapping(value = MEDICINE)
public class MedicineController {
	@Autowired
	private MedicineService medicineService;

     //.................................Add Medicine..................................................................	
	@PostMapping(value = ADD_MEDICINE)
	public ResponseEntity<AdminResponseDTO> addMedicine(@RequestBody @Valid MedicineDTO medicineDTO,
			BindingResult bindingResult) {
		AdminResponseDTO response = medicineService.addMedicine(medicineDTO, bindingResult);
		HttpStatus status = response.isSuccess() ? HttpStatus.CREATED : HttpStatus.BAD_REQUEST;
		return ResponseEntity.status(status).body(response);
	}

//.............................  Category and DosageForm Dropdown  ....................................	
	// GET method to fetch dropdown options for Category and DosageForm
	@GetMapping(value = DROPDOWN_MEDICINE)
	public ResponseEntity<Object> getDropdownOptions() {
		try {
			// Fetching Category and DosageForm enum values
			List<Category> categories = List.of(Category.values());
			List<DosageForm> dosageForms = List.of(DosageForm.values());

			// Returning as a map (both category and dosage form options)
			return new ResponseEntity<>(Map.of("categories", categories, "dosageForms", dosageForms), HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<>("Error fetching dropdown options: " + e.getMessage(), HttpStatus.BAD_REQUEST);
		}
	}

//	   ----------------------------GetAllMedicines---------------------------------------
	@GetMapping(value = GET_ALL_MEDICINE)
	public ResponseEntity<?> getAllMedicines() {
		AdminResponseDTO response = medicineService.getAllMedicine();
		HttpStatus status = response.isSuccess() ? HttpStatus.OK : HttpStatus.NOT_FOUND;
		return ResponseEntity.status(status).body(response);
	}

//	....................................UpdateMedicine..........................................	
	@PutMapping(value = UPATE_MEDICINE)
	public ResponseEntity<AdminResponseDTO> updateMedicine(@PathVariable ObjectId id, 
			@RequestBody @Valid MedicineDTO medicineDTO) {
		try {

			// Call service method with the valid ObjectId
			AdminResponseDTO response = medicineService.updateMedicine(id, medicineDTO);

			HttpStatus status = response.isSuccess() ? HttpStatus.OK : HttpStatus.NOT_FOUND;
			return ResponseEntity.status(status).body(response);

		} catch (IllegalArgumentException e) {
			// Handle invalid ObjectId format
			AdminResponseDTO response = new AdminResponseDTO(false, null, "Invalid Medicine ID format", 400);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}

// ........................................DeleteMedicine...........................................
	@DeleteMapping(value = DELETE_MEDICINE)
	public ResponseEntity<AdminResponseDTO> deleteMedicine(@PathVariable ObjectId id) {
	    try {
	        AdminResponseDTO response = medicineService.deleteMedicine(id);
	        HttpStatus status = response.isSuccess() ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
	        return ResponseEntity.status(status).body(response);
	    } catch (Exception e) {
	        AdminResponseDTO response = new AdminResponseDTO(false, null, "Error deleting medicine: " + e.getMessage(), 500);
	        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
	    }
	}

//.......................................Get One Medicine ........................................
	@GetMapping(value =GET_MEDICINE_BY_ID )
	public ResponseEntity<AdminResponseDTO> getMedicineById(@PathVariable String id) {
	    try {
	        // Convert the String id to ObjectId
	        ObjectId objectId = new ObjectId(id);
	        
	        // Call your service method to fetch the medicine
	        AdminResponseDTO response = medicineService.getMedicineById(objectId);

	        HttpStatus status = response.isSuccess() ? HttpStatus.OK : HttpStatus.NOT_FOUND;
	        return ResponseEntity.status(status).body(response);
	    } catch (IllegalArgumentException e) {
	        // Handle invalid ObjectId format
	        AdminResponseDTO response = new AdminResponseDTO(false, null, "Invalid Medicine ID format", 400);
	        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
	    }
	}

}
