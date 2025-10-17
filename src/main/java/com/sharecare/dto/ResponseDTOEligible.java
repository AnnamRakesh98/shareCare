package com.sharecare.dto;


import org.bson.types.ObjectId;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL) // Only include non-null fields in JSON response
public class ResponseDTOEligible {
    private boolean success;
    private String id; 
    private String message;
    private int status;
    private Boolean bloodConsentDonation; 
}

