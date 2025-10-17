package com.sharecare.entity;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.sharecare.dto.BloodRequestDTO;
import com.sharecare.dto.UserDTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document(collection = "notifications")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Notification {

    @Id
    private String id;
    private BloodRequestDTO requesterDetails;
    private String requesterMobileNumber;
    private List<String> donorIds;
    private String[] actions;
    private UserDTO donorDetails;
    private String type; // ✅ Add a type field (e.g., BLOOD_REQUEST, DONOR_ACCEPTED)
//	public void addAcceptedDonor(BloodRequestAcceptance acceptance) {
//		// TODO Auto-generated method stub
//		
//	}
    
}
