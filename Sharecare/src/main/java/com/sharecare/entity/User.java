package com.sharecare.entity;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.sharecare.utils.ObjectIdSerializer;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document(collection = "User")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User { // This is Common for Both Donor and receiver
	@Id
	@JsonSerialize(using = ObjectIdSerializer.class)
	private ObjectId id; // MongoDB ObjectId

	private String fullName; // required
	private long mobileNumber; // 10 digits
	private String dateOfBirth;// required
	private String gender; // required
	private String bloodType; // required
	private int age; // required
	@Indexed(unique = true)
	private String emailId; // required
	private Double height; // required
	private Double weight; // required
	private List<Address> addresses; // Use List<AddressDTO> if DTOs are preferred
	private boolean basicDetailsCompleted; // required
	private boolean registrationCompleted; // required
	private String medicalConditions; // optional
	private String allergies; // optional
	private String bloodPressure; // optional
	private String diabeticStatus;// required
	private String hivAidsStatus; // required
	private String currentMedications; // optional
	private String emergencyContact; // required
	private String vaccinationStatus; // optional
	private String previousDonations; // optional
	private boolean consentToDonate; // Required
	private List<BloodDonationQuestionnaire> bloodDonationQuationaires;
	private String eligibilityMessage;


	private String lastEligibilityCheckDate;
	private boolean bloodDonationConsonet;
	public void setLastEligibilityCheckDate(LocalDate date) {
        if (date != null) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            this.lastEligibilityCheckDate = date.format(formatter); // Store as String
        }
    }

    public String getLastEligibilityCheckDate() {
        return lastEligibilityCheckDate;
    }

}
