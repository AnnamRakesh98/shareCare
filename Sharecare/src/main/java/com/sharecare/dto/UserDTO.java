package com.sharecare.dto;

import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.sharecare.entity.BloodDonationQuestionnaire;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL) // Ensures null fields are not stored in MongoDB

public class UserDTO {

	private String id;

	@NotBlank(message = "Full name is required and cannot be empty.")
	@Pattern(regexp = "^[A-Za-z ]+$", message = "Full name must contain only letters and spaces.")
	private String fullName;

	@NotBlank(message = "Mobile number is required and cannot be empty.")
	@Pattern(regexp = "^\\d{10}$", message = "Mobile number must be a valid 10-digit number.")
	private String mobileNumber;

	@NotBlank(message = "Date of birth is required and cannot be empty.")
	@Pattern(regexp = "^\\d{2}-\\d{2}-\\d{4}$", message = "Date of birth must be in the format dd-MM-yyyy.")
	private String dateOfBirth;

	@NotBlank(message = "Gender is required.")
	@Pattern(regexp = "^(Male|Female|Other)$", message = "Gender must be either 'Male', 'Female', or 'Other'.")
	private String gender;

	@NotBlank(message = "Blood group is required.")
	@Pattern(regexp = "^(A|B|AB|O)[+-]$", message = "Blood group must be A+, A-, B+, B-, AB+, AB-, O+, or O-.")
	private String bloodType;

	@Min(value = 13, message = "Age must be at least 13 years.")
	@Max(value = 100, message = "Age must be less than or equal to 100.")
	private int age;

	@NotBlank(message = "Email is required.")
	@Email(message = "Invalid email format.")
	private String emailId;

	@NotNull(message = "Height is required.")
	@Min(value = 50, message = "Height must be at least 50 cm.")
	@Max(value = 250, message = "Height must not exceed 250 cm.")
	private Double height;

	@NotNull(message = "Weight is required.")
	@Min(value = 20, message = "Weight must be at least 20 kg.")
	@Max(value = 300, message = "Weight must not exceed 300 kg.")
	private Double weight;

	@NotEmpty(message = "At least one address is required.")
	@Valid
	private List<AddressDTO> addresses;

	private boolean basicDetailsCompleted;

	private boolean registrationCompleted;

	@Size(max = 255, message = "Medical conditions should not exceed 255 characters.")
	private String medicalConditions;

	@Size(max = 255, message = "Allergies should not exceed 255 characters.")
	private String allergies;

	@Size(max = 100, message = "Blood pressure details should not exceed 100 characters.")
	private String bloodPressure;

	@NotBlank(message = "Diabetic status is required.")
	private String diabeticStatus;

	@NotBlank(message = "HIV/AIDS status is required.")
	private String hivAidsStatus;

	@Size(max = 255, message = "Current medications should not exceed 255 characters.")
	private String currentMedications;

	@NotBlank(message = "Emergency contact is required.")
	@Pattern(regexp = "^\\d{10}$", message = "Emergency contact must be a valid 10-digit number.")
	private String emergencyContact;

	@Size(max = 100, message = "Vaccination status should not exceed 100 characters.")
	private String vaccinationStatus;

	@Size(max = 255, message = "Previous donations should not exceed 255 characters.")
	private String previousDonations;

	@NotNull(message = "Consent to donate is required.")
	private boolean consentToDonate; //
	private String eligibilityMessage;
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
	private LocalDate lastEligibilityCheckDate;
	private boolean bloodDonationConsonet;

	// Trim method to clean input values
	public void trimFields() {
		this.fullName = (this.fullName != null) ? this.fullName.trim() : null;
		this.mobileNumber = (this.mobileNumber != null) ? this.mobileNumber.trim() : null;
		this.dateOfBirth = (this.dateOfBirth != null) ? this.dateOfBirth.trim() : null;
		this.gender = (this.gender != null) ? this.gender.trim() : null;
		this.bloodType = (this.bloodType != null) ? this.bloodType.trim() : null;
		this.emailId = (this.emailId != null) ? this.emailId.trim() : null;
		this.medicalConditions = (this.medicalConditions != null) ? this.medicalConditions.trim() : null;
		this.allergies = (this.allergies != null) ? this.allergies.trim() : null;
		this.bloodPressure = (this.bloodPressure != null) ? this.bloodPressure.trim() : null;
		this.diabeticStatus = (this.diabeticStatus != null) ? this.diabeticStatus.trim() : null;
		this.hivAidsStatus = (this.hivAidsStatus != null) ? this.hivAidsStatus.trim() : null;
		this.currentMedications = (this.currentMedications != null) ? this.currentMedications.trim() : null;
		this.emergencyContact = (this.emergencyContact != null) ? this.emergencyContact.trim() : null;
		this.vaccinationStatus = (this.vaccinationStatus != null) ? this.vaccinationStatus.trim() : null;
		this.previousDonations = (this.previousDonations != null) ? this.previousDonations.trim() : null;

		if (addresses != null) {
			for (AddressDTO address : addresses) {
				address.trimFields();
			}
		}

	}

	public void setMedicalConditions(String medicalConditions) {
		this.medicalConditions = (medicalConditions == null || medicalConditions.trim().isEmpty()) ? null
				: medicalConditions;
	}

	public void setAllergies(String allergies) {
		this.allergies = (allergies == null || allergies.trim().isEmpty()) ? null : allergies;
	}

	public void setBloodPressure(String bloodPressure) {
		this.bloodPressure = (bloodPressure == null || bloodPressure.trim().isEmpty()) ? null : bloodPressure;
	}

	public void setCurrentMedications(String currentMedications) {
		this.currentMedications = (currentMedications == null || currentMedications.trim().isEmpty()) ? null
				: currentMedications;
	}

	public void setVaccinationStatus(String vaccinationStatus) {
		this.vaccinationStatus = (vaccinationStatus == null || vaccinationStatus.trim().isEmpty()) ? null
				: vaccinationStatus;
	}

	public void setPreviousDonations(String previousDonations) {
		this.previousDonations = (previousDonations == null || previousDonations.trim().isEmpty()) ? null
				: previousDonations;
	}

}

//package com.sharecare.dto;
//
//import java.util.List;
//import jakarta.validation.Valid;
//import jakarta.validation.constraints.*;
//import lombok.AllArgsConstructor;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//public class UserDTO {
//
//    private String id;
//
//    @NotBlank(message = "Full name is required and cannot be empty.")
//    @Pattern(regexp = "^[A-Za-z ]+$", message = "Full name must contain only letters and spaces.")
//    private String fullName;
//
//    @NotBlank(message = "Mobile number is required and cannot be empty.")
//    @Pattern(regexp = "^\\d{10}$", message = "Mobile number must be a valid 10-digit number.")
//    private String mobileNumber;
//
//    @NotBlank(message = "Date of birth is required and cannot be empty.")
//    @Pattern(regexp = "^\\d{4}-\\d{2}-\\d{2}$", message = "Date of birth must be in the format yyyy-MM-dd.")
//    private String dateOfBirth;
//
//    @NotBlank(message = "Gender is required.")
//    @Pattern(regexp = "^(Male|Female|Other)$", message = "Gender must be either 'Male', 'Female', or 'Other'.")
//    private String gender;
//
//    @NotBlank(message = "Blood group is required.")
//    @Pattern(regexp = "^(A|B|AB|O)[+-]$", message = "Blood group must be A+, A-, B+, B-, AB+, AB-, O+, or O-.")
//    private String bloodType;
//
//    @Min(value = 13, message = "Age must be at least 13 years.")
//    @Max(value = 100, message = "Age must be less than or equal to 100.")
//    private int age;
//
//    @NotBlank(message = "Email is required.")
//    @Email(message = "Invalid email format.")
//    private String emailId;
//
//    @NotNull(message = "Height is required.")
//    @Min(value = 50, message = "Height must be at least 50 cm.")
//    @Max(value = 250, message = "Height must not exceed 250 cm.")
//    private Double height;
//
//    @NotNull(message = "Weight is required.")
//    @Min(value = 20, message = "Weight must be at least 20 kg.")
//    @Max(value = 300, message = "Weight must not exceed 300 kg.")
//    private Double weight;
//
//    @NotEmpty(message = "At least one address is required.")
//    @Valid
//    private List<AddressDTO> addresses;
//
//    private boolean registrationCompleted;
//
//    @Size(max = 255, message = "Medical conditions should not exceed 255 characters.")
//    private String medicalConditions;
//
//    @Size(max = 255, message = "Allergies should not exceed 255 characters.")
//    private String allergies;
//
//    @Size(max = 100, message = "Blood pressure details should not exceed 100 characters.")
//    private String bloodPressure;
//
//    @NotBlank(message = "Diabetic status is required.")
//    private String diabeticStatus;
//
//    @NotBlank(message = "HIV/AIDS status is required.")
//    private String hivAidsStatus;
//
//    @Size(max = 255, message = "Current medications should not exceed 255 characters.")
//    private String currentMedications;
//
//    @NotBlank(message = "Emergency contact is required.")
//    @Pattern(regexp = "^\\d{10}$", message = "Emergency contact must be a valid 10-digit number.")
//    private String emergencyContact;
//
//    @Size(max = 100, message = "Vaccination status should not exceed 100 characters.")
//    private String vaccinationStatus;
//
//    @Size(max = 255, message = "Previous donations should not exceed 255 characters.")
//    private String previousDonations;
//
//    @NotBlank(message = "Consent to donate is required.")
//    @Pattern(regexp = "^(Yes|No)$", message = "Consent to donate must be 'Yes' or 'No'.")
//    private String consentToDonate;
//
//    // Trim method to clean input values
//    public void trimFields() {
//        this.fullName = (this.fullName != null) ? this.fullName.trim() : null;
//        this.mobileNumber = (this.mobileNumber != null) ? this.mobileNumber.trim() : null;
//        this.dateOfBirth = (this.dateOfBirth != null) ? this.dateOfBirth.trim() : null;
//        this.gender = (this.gender != null) ? this.gender.trim() : null;
//        this.bloodType = (this.bloodType != null) ? this.bloodType.trim() : null;
//        this.emailId = (this.emailId != null) ? this.emailId.trim() : null;
//        this.medicalConditions = (this.medicalConditions != null) ? this.medicalConditions.trim() : null;
//        this.allergies = (this.allergies != null) ? this.allergies.trim() : null;
//        this.bloodPressure = (this.bloodPressure != null) ? this.bloodPressure.trim() : null;
//        this.diabeticStatus = (this.diabeticStatus != null) ? this.diabeticStatus.trim() : null;
//        this.hivAidsStatus = (this.hivAidsStatus != null) ? this.hivAidsStatus.trim() : null;
//        this.currentMedications = (this.currentMedications != null) ? this.currentMedications.trim() : null;
//        this.emergencyContact = (this.emergencyContact != null) ? this.emergencyContact.trim() : null;
//        this.vaccinationStatus = (this.vaccinationStatus != null) ? this.vaccinationStatus.trim() : null;
//        this.previousDonations = (this.previousDonations != null) ? this.previousDonations.trim() : null;
//        this.consentToDonate = (this.consentToDonate != null) ? this.consentToDonate.trim() : null;
//
//        if (addresses != null) {
//            for (AddressDTO address : addresses) {
//                address.trimFields();
//            }
//        }
//    }
//}
