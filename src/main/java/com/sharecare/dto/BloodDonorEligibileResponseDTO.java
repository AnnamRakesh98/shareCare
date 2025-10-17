package com.sharecare.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BloodDonorEligibileResponseDTO {
    private int id;
    private String selectedOption;
}
