package com.sharecare.dto;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserResponsesWrapper {
    private List<BloodDonorEligibileResponseDTO> userResponses;
}
