package com.sharecare.services;

import java.util.List;
import org.springframework.stereotype.Service;

import com.sharecare.dto.BloodDonorEligibileResponseDTO;


@Service
public class BloodDonorEligibilityService {

    public boolean evaluateEligibility(List<BloodDonorEligibileResponseDTO> userResponses) {
        for (BloodDonorEligibileResponseDTO response : userResponses) {
            if (!isEligibleResponse(response.getId(), response.getSelectedOption())) {
                return false;
            }
        }
        return true;
    }

    private boolean isEligibleResponse(int questionId, String selectedOption) {
        switch (questionId) {
            case 1: 
                return "YES".equalsIgnoreCase(selectedOption);
            case 2: 
                return "NO".equalsIgnoreCase(selectedOption);
            case 3: 
                return "NO".equalsIgnoreCase(selectedOption);
            case 4: 
                return "NO".equalsIgnoreCase(selectedOption);
            case 5: 
                return "NO".equalsIgnoreCase(selectedOption);
            case 6: 
                return "NO".equalsIgnoreCase(selectedOption);
            case 7:
                return "NO".equalsIgnoreCase(selectedOption);
            case 8: 
                return "NO".equalsIgnoreCase(selectedOption);
            case 9: 
                return "NO".equalsIgnoreCase(selectedOption);
            case 10: 
                return "NO".equalsIgnoreCase(selectedOption);
            case 11:
                return "NO".equalsIgnoreCase(selectedOption);
            case 12: 
                return "NO".equalsIgnoreCase(selectedOption);
        
            default:
                return true;
        }
    }
}
