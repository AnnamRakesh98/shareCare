package com.sharecare.dto;

import jakarta.validation.constraints.*;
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

    @NotBlank(message = "Suffering since is required")
    private String sufferingSince;

    private String patientMedicalHistory;

    @NotBlank(message = "Hospital name is required")
    private String hospitalName;

    @NotBlank(message = "Hospital address is required")
    private String hospitalAddress;

    @NotBlank(message = "Hospital contact number is required")
    @Pattern(regexp = "^\\d{10}$", message = "Invalid hospital contact number")
    private String hospitalContactNumber;

    @NotBlank(message = "Doctor's name is required")
    private String doctorName;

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

    @NotBlank(message = "Date to donate is required")
    private String dateToDonate;

    private String preferredDonationDate;
    @NotBlank(message = "Supporting document is required")
    private String supportingDocumentPath; 


    private String additionalDetails;

    private String remarksInstructionsForDonors;

    @NotNull(message = "Consent must be provided")
    private Boolean consent;
 }
