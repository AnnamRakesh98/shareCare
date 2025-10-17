package com.sharecare.services;

import java.util.List;
import java.util.Optional;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;

import com.sharecare.dto.AdminResponseDTO;
import com.sharecare.dto.MedicineDTO;
import com.sharecare.entity.Medicine;
import com.sharecare.repository.MedicineRepository;

@Service
public class MedicineServiceImpl implements MedicineService {
	@Autowired
	private MedicineRepository medicineRepository;

	// ..................... Method to save Medicine...........................................................
	// details........................................
	@Override
	public AdminResponseDTO addMedicine(MedicineDTO medicineDTO, BindingResult bindingResult) {
		if (bindingResult.hasErrors()) {
			StringBuilder errorMessage = new StringBuilder();
			List<ObjectError> errors = bindingResult.getAllErrors();
			for (ObjectError error : errors) {
				errorMessage.append(error.getDefaultMessage()).append("\n");
			}
			return new AdminResponseDTO(false, null, errorMessage.toString(), 400);
      }
		try {
			// Convert DTO to Medicine entity
			Medicine medicine = new Medicine();
			medicine.setMedicineName(medicineDTO.getMedicineName());
			medicine.setCategory(medicineDTO.getCategory());
			medicine.setManufacturerName(medicineDTO.getManufacturerName());
			medicine.setManufacturingDate(medicineDTO.getManufacturingDate());
			medicine.setExpiryDate(medicineDTO.getExpiryDate());
			medicine.setDosageForm(medicineDTO.getDosageForm());
			medicine.setStrength(medicineDTO.getStrength());
			medicine.setDescription(medicineDTO.getDescription());
			// Save the medicine object to MongoDB
			medicineRepository.save(medicine);
			return new AdminResponseDTO(true, medicine, "Medicine Added Successfully", 201);
		} catch (Exception e) {
			// Handle any unexpected exceptions
			return new AdminResponseDTO(false, null, "Error adding medicine: " + e.getMessage(), 500);
		}
	}

	// ..................... Method to Update Medicine........................................

	@Override
	public AdminResponseDTO updateMedicine(ObjectId id, MedicineDTO medicineDTO) {
		try {
			// Find the medicine by ID
			Optional<Medicine> optionalMedicine = medicineRepository.findById(id);
			if (optionalMedicine.isEmpty()) {
				return new AdminResponseDTO(false, null, "Medicine not found for id: " + id, 404);
			}

			Medicine medicine = optionalMedicine.get();

			// Update medicine details
			medicine.setMedicineName(medicineDTO.getMedicineName());
			medicine.setCategory(medicineDTO.getCategory());
			medicine.setManufacturerName(medicineDTO.getManufacturerName());
			medicine.setManufacturingDate(medicineDTO.getManufacturingDate());
			medicine.setExpiryDate(medicineDTO.getExpiryDate());
			medicine.setDosageForm(medicineDTO.getDosageForm());
			medicine.setStrength(medicineDTO.getStrength());
			medicine.setDescription(medicineDTO.getDescription());

			// Save updated medicine to the database
			Medicine updatedMedicine = medicineRepository.save(medicine);

			// Return success response
			return new AdminResponseDTO(true, updatedMedicine, "Medicine updated successfully", 200);
		} catch (Exception e) {
			// Handle unexpected exceptions
			return new AdminResponseDTO(false, null, "Error updating medicine: " + e.getMessage(), 500);
		}
	}

	// ..................... Method to Delete Medicine.............................

	@Override
	public AdminResponseDTO deleteMedicine(ObjectId id) {
		try {
			// Check if the medicine exists
			if (!medicineRepository.existsById(id)) {
				throw new RuntimeException("Medicine not found for ID: " + id);
			}

			// Delete the medicine
			medicineRepository.deleteById(id);

			// Return success response
			return new AdminResponseDTO(true, null, "Medicine deleted successfully", 200);
		} catch (Exception e) {
			// Return error response
			return new AdminResponseDTO(false, null, "Error deleting medicine: " + e.getMessage(), 400);
		}
	}
//.................................................Get All Medicine..........................................
	@Override
	public AdminResponseDTO getAllMedicine() {
		try {
			List<Medicine> getAllMedicine = medicineRepository.findAll();
			if (getAllMedicine.isEmpty()) {

				return new AdminResponseDTO(false, null, "Medicines Not Found", 404);
			}
			return new AdminResponseDTO(true, getAllMedicine, "retrieved successfully", 200);
		} catch (Exception e) {
			// Handle unexpected exceptions and return an error response
			return new AdminResponseDTO(false, null, "Error retrieving admins: " + e.getMessage(), 500);
		}
	}
	
//	.......................................Get One Medicine..................................................
	public AdminResponseDTO getMedicineById(ObjectId id) {
	    Optional<Medicine> optionalMedicine = medicineRepository.findById(id);
	    if (optionalMedicine.isEmpty()) {
	        return new AdminResponseDTO(false, null, "Medicine not found for id: " + id, 404);
	    }
	    return new AdminResponseDTO(true, optionalMedicine.get(), "Medicine retrieved successfully", 200);
	}

}
