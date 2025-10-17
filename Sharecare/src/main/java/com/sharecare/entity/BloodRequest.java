package com.sharecare.entity;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.sharecare.utils.ObjectIdSerializer;

import lombok.Data;

@Data
@Document(collection = "blood_request")
public class BloodRequest {
    @Id
	@JsonSerialize(using = ObjectIdSerializer.class)
	private ObjectId objectid;
    private String patientName;
    private byte patientAge;
    private String bloodGroupNeeded;
    private String diseaseDetails;
    private String sufferingSince;
    private String patientMedicalHistory;
    private String hospitalName;
    private String hospitalAddress;
    private String hospitalContactNumber;
    private String doctorName;
    private String requesterName;
    private String requesterContactNumber;
    private String relationshipToPatient;
    private int numberOfUnitsNeeded;
    private String dateToDonate;
    private String preferredDonationDate;
    private String supportingDocumentPath;
    private String additionalDetails;
    private String remarksInstructionsForDonors;
    private boolean consent;
    
    }
