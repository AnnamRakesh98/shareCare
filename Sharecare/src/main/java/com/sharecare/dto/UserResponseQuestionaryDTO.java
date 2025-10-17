package com.sharecare.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL) // Excludes null fields
public class UserResponseQuestionaryDTO {
    private boolean sucess;
    private String id;
    private String eligibilityMessage;
    private int status;
    private String date; // Store date in response
	private boolean bloodDonationConsonet; 
   
}

