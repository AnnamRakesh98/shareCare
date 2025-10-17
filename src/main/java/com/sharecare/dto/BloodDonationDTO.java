package com.sharecare.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class BloodDonationDTO {

    @NotBlank(message = "Donor name is required")
    private String donorName;

    @NotNull(message = "Mobile number is required")
    @Pattern(regexp = "\\d{10}", message = "Invalid mobile number")
    private String mobileNumber;

    @NotBlank(message = "Blood group is required")
    private String bloodGroup;

    @NotNull(message = "Age is required")
    @Min(value = 18, message = "Age must be at least 18")
    @Max(value = 65, message = "Age must be at most 65")
    private Integer age;

    @NotBlank(message = "Gender is required")
    private String gender;

    @NotNull(message = "Weight is required")
    @Min(value = 50, message = "Weight must be at least 50kg")
    private Double weight;

    @NotBlank(message = "Address is required")
    private String address;

    @NotNull(message = "Latitude is required")
    private Double latitude;

    @NotNull(message = "Longitude is required")
    private Double longitude;

    @NotBlank(message = "Tattoo status is required")
    private String tattoo;

    @NotBlank(message = "HIV status is required")
    private String hivStatus;

    @NotBlank(message = "Donor status is required")
    private String donorStatus;

    @NotBlank(message = "Last donation date is required")
    private String lastDonationDate;

    @NotNull(message = "Consent is required")
    private Boolean consentGiven;

    // Trim fields to avoid leading/trailing spaces
    public void trimFields() {
        this.donorName = (this.donorName != null) ? this.donorName.trim() : null;
        this.mobileNumber = (this.mobileNumber != null) ? this.mobileNumber.trim() : null;
        this.bloodGroup = (this.bloodGroup != null) ? this.bloodGroup.trim().toUpperCase() : null;
        this.gender = (this.gender != null) ? this.gender.trim() : null;
        this.address = (this.address != null) ? this.address.trim() : null;
        this.tattoo = (this.tattoo != null) ? this.tattoo.trim() : null;
        this.hivStatus = (this.hivStatus != null) ? this.hivStatus.trim() : null;
        this.donorStatus = (this.donorStatus != null) ? this.donorStatus.trim() : null;
        this.lastDonationDate = (this.lastDonationDate != null) ? this.lastDonationDate.trim() : null;
}
}