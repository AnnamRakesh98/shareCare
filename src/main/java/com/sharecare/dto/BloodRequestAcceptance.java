package com.sharecare.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL) // Only include non-null fields in JSON response
public class BloodRequestAcceptance {
    private String donorId;
    private String notificationId; // Unique ID for the request notification
    private boolean requestAccepted; // true -> Accepted, false -> Not Accepted
    private boolean bloodDonationStatus; // true -> Accepted, false -> After blood DonationStatus
    private boolean bloodDonationThanksMessage;


}
