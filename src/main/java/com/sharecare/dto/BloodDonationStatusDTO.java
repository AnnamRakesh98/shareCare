package com.sharecare.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL) // Only include non-null fields in JSON response
public class BloodDonationStatusDTO {
	private boolean bloodDonationStatus;
	private String bloodDonatedDate; // After Blood Donation it should Update
	private String message;
	private int status;
 
}
