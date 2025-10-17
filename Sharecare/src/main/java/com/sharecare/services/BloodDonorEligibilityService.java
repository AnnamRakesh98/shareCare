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
            case 1: // Do you weight at least 50 kg ?
                return "YES".equalsIgnoreCase(selectedOption);
            case 2: // Do you have a history of heart disease, stroke, or high blood pressure requiring medication?
                return "NO".equalsIgnoreCase(selectedOption);
            case 3: // Are you currently being treated for diabetes with insulin injections?
                return "NO".equalsIgnoreCase(selectedOption);
            case 4: // Have you been diagnosed with cancer, kidney disease, or liver disease?
                return "NO".equalsIgnoreCase(selectedOption);
            case 5: // Do you have asthma that requires regular medication or hospitalization?
                return "NO".equalsIgnoreCase(selectedOption);
            case 6: // Have you ever tested positive for malaria, tuberculosis (TB), or had a recent infection?
                return "NO".equalsIgnoreCase(selectedOption);
            case 7: // In the last 12 months, have you had a tattoo, body piercing, or acupuncture?
                return "NO".equalsIgnoreCase(selectedOption);
            case 8: // Have you been hospitalized or had major surgery in the last 6 months?
                return "NO".equalsIgnoreCase(selectedOption);
            case 9: // Have you traveled to an area with a high risk of malaria, dengue, or Zika virus in the past 6 months?
                return "NO".equalsIgnoreCase(selectedOption);
            case 10: // Have you received any live vaccines (e.g., MMR, polio, yellow fever or COVID) in the last 4 weeks?
                return "NO".equalsIgnoreCase(selectedOption);
            case 11: // Do you smoke or consume alcohol excessively?
                return "NO".equalsIgnoreCase(selectedOption);
            case 12: // Do you have a cold, flu, fever, sore throat, or any ongoing infection?
                return "NO".equalsIgnoreCase(selectedOption);
            default:
                return true;
        }
    }
}
