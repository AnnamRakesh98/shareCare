package com.sharecare.dto;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.sharecare.entity.BloodRequest;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL) // Ensures null fields are not stored in MongoDB

public class UserUpdateDTO {

	private String id;
	private String userId; // Auto Generated

	private String fullName;

	private String mobileNumber;

	private String gender;

	private String bloodType;

	private int age;

	private String emailId;
	
	private Double height;

	private Double weight;

	private List<AddressDTO> addresses;

	private boolean basicDetailsCompleted;

	private boolean registrationCompleted;

	private String medicalConditions;

	private String allergies;

	private String bloodPressure;

	private String diabeticStatus;

	private String hivAidsStatus;

	private String currentMedications;

	private String emergencyContact;

	private String vaccinationStatus;

	private String previousDonations;

	private boolean consentToDonate; //
	private boolean bloodDonationStatus; // Required(Pending,Completed)
	private String bloodDonatedDate; // After Blood Donation it should Update
	private String eligibilityMessage;
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
	private String bloodDonationCreatedDate;
//	private boolean BloodDonationConsent;
	private List<BloodRequestDTO> bloodRequests;
	private String profilepic;
	private String rewardPoints;
	private Boolean isDonated;
	private String referralCode;

	public void setbBoodDonationCreatedDate(LocalDate date) {
		if (date != null) {
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
			this.bloodDonationCreatedDate = date.format(formatter); // Store as String
		}
	}

	public String getBloodDonationCreatedDate() {
		return bloodDonationCreatedDate;
	}

	// Trim method to clean input values
	public void trimFields() {
		this.fullName = (this.fullName != null) ? this.fullName.trim() : null;
		this.mobileNumber = (this.mobileNumber != null) ? this.mobileNumber.trim() : null;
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

	public void setBloodRequests(List<BloodRequestDTO> bloodRequests) {
		this.bloodRequests = (bloodRequests == null || bloodRequests.isEmpty()) ? null : bloodRequests;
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
