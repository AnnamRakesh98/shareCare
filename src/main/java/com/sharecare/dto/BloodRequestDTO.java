package com.sharecare.dto;

import java.util.List;

import org.springframework.data.mongodb.core.mapping.DBRef;

import com.sharecare.entity.User;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class BloodRequestDTO {
	private String id;

	@NotBlank(message = "Patient name is required")
	private String patientName;

	@Min(value = 0, message = "Patient age must be at least 0")
	@Max(value = 120, message = "Patient age must not exceed 120")
	private byte patientAge;

	@NotBlank(message = "Blood group is required")
	private String bloodGroupNeeded;

	@NotBlank(message = "Disease details are required")
	private String diseaseDetails;

	@NotBlank(message = "Hospital name is required")
	private String hospitalName;

	@NotBlank(message = "Hospital address is required")
	private String hospitalAddress;

	@NotBlank(message = "Requester name is required")
	private String requesterName;

	@NotBlank(message = "Requester contact number is required")
	@Pattern(regexp = "^\\d{10}$", message = "Invalid requester contact number")
	private String requesterContactNumber;

	@NotBlank(message = "Relationship to patient is required")
	private String relationshipToPatient;

	@Min(value = 1, message = "Number of units must be at least 1")
	@Max(value = 10, message = "Number of units must not exceed 10")
	private int numberOfUnitsNeeded;

	private String preferredDonationDate;
 
	private String bloodNeededTime;
	private String reason;
	private String critical;
	@NotNull(message = "Consent must be provided")
	private Boolean consent;
	@NotBlank(message = "Patient selfie is required")
    private String patientSelfy;

    @NotBlank(message = "Supporting document path is required")
    
  
    private String supportingDocumentPath;
  
    @DBRef // MongoDB reference
    private User donor; // Stores the donor who accepted the request
  
    private List<BloodRequestAcceptance> acceptedDonors;
    

 
  
}
