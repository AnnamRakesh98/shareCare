package com.sharecare.entity;

import java.util.ArrayList;
import java.util.List;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.sharecare.dto.BloodRequestAcceptance;
import com.sharecare.utils.ObjectIdSerializer;

import lombok.Data;

@Data
public class BloodRequest {
    @Id
    @JsonSerialize(using = ObjectIdSerializer.class)
    private ObjectId objectid;
    private String patientName;
    private byte patientAge;
    private String bloodGroupNeeded;
    private String diseaseDetails;
    private String hospitalName;
    private String hospitalAddress;
    private String requesterName;
    private String requesterContactNumber;
    private String relationshipToPatient;
    private int numberOfUnitsNeeded;
    private String preferredDonationDate;
    private String bloodNeededTime;
    private String reason;
    private String critical;
    private boolean consent;
    private String patientSelfy;
    private String supportingDocumentPath;
    @DBRef // MongoDB reference
    private User donor; // Stores the donor who accepted the request
    private List<BloodRequestAcceptance> acceptedDonors;

    public BloodRequest() {
        this.acceptedDonors = new ArrayList<>();
    }

    public BloodRequest(int numberOfUnitsNeeded) {
        this.numberOfUnitsNeeded = numberOfUnitsNeeded;
        this.acceptedDonors = new ArrayList<>();
    }
}