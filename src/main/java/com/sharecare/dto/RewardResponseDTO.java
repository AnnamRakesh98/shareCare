package com.sharecare.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL) // Only include non-null fields in JSON response
public class RewardResponseDTO {
	private boolean success;
	private boolean bloodDonationThanksMessage;
    private int rewardPoints;
    private String message;
    private int status;


}
