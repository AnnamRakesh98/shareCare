package com.sharecare.services;

import org.bson.types.ObjectId;
import org.springframework.validation.BindingResult;

import com.sharecare.dto.AdminResponseDTO;
import com.sharecare.dto.MedicineDTO;

public interface MedicineService {
//	AdminResponseDTO addMedicine(MedicineDTO medicineDTO);
	AdminResponseDTO addMedicine(MedicineDTO medicineDTO, BindingResult bindingResult);
	AdminResponseDTO updateMedicine(ObjectId id, MedicineDTO medicineDTO);
	AdminResponseDTO deleteMedicine(ObjectId id);
	AdminResponseDTO getAllMedicine();
	AdminResponseDTO getMedicineById(ObjectId objectId);
	
}
