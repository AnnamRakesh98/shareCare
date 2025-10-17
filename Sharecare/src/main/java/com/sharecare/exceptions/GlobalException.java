package com.sharecare.exceptions;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.sharecare.dto.AdminApiResponseDTO;
import com.sharecare.dto.AdminResponseDTO;

@RestControllerAdvice
public class GlobalException {
	

	@ExceptionHandler(AdminAlreadyExistsException.class)
	public ResponseEntity<String> AdminAlreadyExistsException(AdminAlreadyExistsException ex) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
	}
	@ExceptionHandler(UnauthorizedException.class)
	public ResponseEntity<String> handleUnauthorizedException(UnauthorizedException ex){
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(ex.getMessage());
	}
//
//	@ExceptionHandler(Exception.class) // Generic exception handler
//	public ResponseEntity<String> handleException(Exception ex) {
//		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An error occurred: " + ex.getMessage());
//	}

    @ExceptionHandler(Exception.class)
    public ResponseEntity<AdminResponseDTO> handleException(Exception e) {
        AdminResponseDTO response = new AdminResponseDTO(false, null, "An unexpected error occurred: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR.value());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<AdminApiResponseDTO> handleValidationExceptions(MethodArgumentNotValidException ex) {
        // Collect field-specific validation errors
        Map<String, String> errors = new HashMap<>();
        for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            errors.put(error.getField(), error.getDefaultMessage());
        }

        // Prepare a user-friendly error message
        String errorMessage = errors.entrySet().stream()
                .map(entry -> entry.getKey() + ": " + entry.getValue())
                .findFirst() // Retrieve the first error message for simplicity
                .orElse("Validation failed");

        AdminApiResponseDTO response = new AdminApiResponseDTO(
                "Validation failed for field: " + errorMessage,
                HttpStatus.BAD_REQUEST.value()
        );
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }
}
