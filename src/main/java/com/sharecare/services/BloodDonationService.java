package com.sharecare.services;

import org.bson.types.ObjectId;
import org.springframework.validation.BindingResult;

import com.sharecare.dto.BloodDonationDTO;
import com.sharecare.dto.ResponseDTOforAll;


public interface BloodDonationService {
	ResponseDTOforAll addDonorDetails(BloodDonationDTO bloodDonationDTO , BindingResult bindingResult);
	ResponseDTOforAll getDonorById(ObjectId id);
	ResponseDTOforAll getAllDonors();
	ResponseDTOforAll deleteDonorById(ObjectId id);
	ResponseDTOforAll updateDonorById(ObjectId id,BloodDonationDTO bloodDonationDTO);
	
}