package com.sharecare.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sharecare.dto.BloodDonorEligibileResponseDTO;
import com.sharecare.dto.UserResponseQuestionaryDTO;
import com.sharecare.dto.UserResponsesWrapper;
import com.sharecare.entity.User;
import com.sharecare.services.BloodDonorEligibilityService;
import com.sharecare.services.UserService;

@RestController
@RequestMapping("/eligibility")
public class BloodDonationEligibilityController {

    @Autowired
    private BloodDonorEligibilityService eligibilityService;

    @Autowired
    private UserService userService;

    @PostMapping("/check/{mobileNumber}")
    public ResponseEntity<UserResponseQuestionaryDTO> checkEligibility(
            @PathVariable String mobileNumber,
            @RequestBody UserResponsesWrapper userResponsesWrapper) {

        try {
            List<BloodDonorEligibileResponseDTO> userResponses = userResponsesWrapper.getUserResponses();
            boolean isEligible = eligibilityService.evaluateEligibility(userResponses);

            User user = userService.findUserByMobileNumber(Long.parseLong(mobileNumber));

            if (user == null) {
                UserResponseQuestionaryDTO response = new UserResponseQuestionaryDTO();
                response.setSucess(false);
                response.setEligibilityMessage("User not found with this mobile number: " + mobileNumber);
                response.setStatus(HttpStatus.NOT_FOUND.value());
                return ResponseEntity.status(response.getStatus()).body(response);
            }

            String message = isEligible ? "You are eligible to donate blood." : "You are not eligible to donate blood.";
            UserResponseQuestionaryDTO response = userService.storeEligibilityMessage(mobileNumber, message);

            return ResponseEntity.status(response.getStatus()).body(response);

        } catch (NumberFormatException e) {
            UserResponseQuestionaryDTO response = new UserResponseQuestionaryDTO();
            response.setSucess(false);
            response.setEligibilityMessage("Invalid mobile number format: " + mobileNumber);
            response.setStatus(HttpStatus.BAD_REQUEST.value());
            return ResponseEntity.status(response.getStatus()).body(response);
        } catch (Exception e) {
            UserResponseQuestionaryDTO response = new UserResponseQuestionaryDTO();
            response.setSucess(false);
            response.setEligibilityMessage("An error occurred while checking eligibility: " + e.getMessage());
            response.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
            return ResponseEntity.status(response.getStatus()).body(response);
        }
    }


}
