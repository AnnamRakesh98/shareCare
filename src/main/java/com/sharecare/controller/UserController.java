package com.sharecare.controller;

import static com.sharecare.utils.ShareCareUtils.DELETE_USER_BY_ID;
import static com.sharecare.utils.ShareCareUtils.GET_ALL_USERS;
import static com.sharecare.utils.ShareCareUtils.GET_USER_BY_MOBILENUMBER;
import static com.sharecare.utils.ShareCareUtils.UPDATE_USER;
import static com.sharecare.utils.ShareCareUtils.UPDATE_USER_ADDRESS;
import static com.sharecare.utils.ShareCareUtils.USER;
import static com.sharecare.utils.ShareCareUtils.USER_BASIC_DETAILS;
import static com.sharecare.utils.ShareCareUtils.USER_FILTER_CITY_OR_GENDER;
import static com.sharecare.utils.ShareCareUtils.USER_RESEND_OTP;
import static com.sharecare.utils.ShareCareUtils.USER_SAVE_ADDRESS;
import static com.sharecare.utils.ShareCareUtils.USER_SIGN_UP_OR_SIGN_IN;
import static com.sharecare.utils.ShareCareUtils.USER_VERIFY_OTP;

import java.time.LocalDate;
import java.util.Map;
import java.util.Optional;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sharecare.dto.AddressDTO;
import com.sharecare.dto.BloodDonationStatusDTO;
import com.sharecare.dto.ResponseDTO;
import com.sharecare.dto.UserDTO;
import com.sharecare.dto.UserResponseDTO;
import com.sharecare.dto.UserUpdateDTO;
import com.sharecare.entity.User;
import com.sharecare.repository.UserRepository;
import com.sharecare.services.UserService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@RestController
@RequestMapping(value = USER)
public class UserController {
	 private final UserRepository userRepository;

	    public UserController(UserRepository userRepository) {
	        this.userRepository = userRepository;
	    }
	@Autowired
	private UserService userService;

//...............................Method for SignUp Or SignIn..................................................................
	@PostMapping(value = USER_SIGN_UP_OR_SIGN_IN)
	public ResponseEntity<ResponseDTO> registerOrLogin(@RequestBody UserDTO userDTO, HttpSession session) {
		ResponseDTO response = userService.signInOrSignUp(userDTO.getFullName().trim(),
				userDTO.getMobileNumber().trim(), session);
		return ResponseEntity.status(response.getStatus()).body(response);
	}

//................................Method For VerifyOTP.....................................................................
	@PostMapping(value = USER_VERIFY_OTP)
	public ResponseEntity<ResponseDTO> verifyOtp(@RequestBody Map<String, String> otpData, HttpSession session) {
		String enterOtp = otpData.get("enteredOtp").trim();
		String mobileNumber = otpData.get("mobileNumber").trim();

		ResponseDTO response = userService.verifyOtp(enterOtp, mobileNumber, session);
		return ResponseEntity.status(response.getStatus()).body(response);

	}

//...............................Method for Resend OTP................................................	
	@PostMapping(value = USER_RESEND_OTP)
	public ResponseEntity<ResponseDTO> resendOtp(@RequestBody Map<String, String> requestData, HttpSession session) {
		String mobileNumber = requestData.get("mobileNumber").trim();
		ResponseDTO response = userService.resendOtp(mobileNumber, session);
		return ResponseEntity.status(response.getStatus()).body(response);
	}

//	.........................Method For Basic Details of User to Complete Registration proccess...........................................................
	@PostMapping(value = USER_BASIC_DETAILS)
	public ResponseEntity<ResponseDTO> completeRegistration(@RequestBody UserDTO userDTO, HttpSession session) {
// Call the service method to complete the registration
		ResponseDTO response = userService.completeRegistration(userDTO.getMobileNumber(), userDTO);

// Return the response with the appropriate status code
		return ResponseEntity.status(response.getStatus()).body(response);
	}

//	..........................Method For Save Address proccess...........................................................

	@PostMapping(value = USER_SAVE_ADDRESS)
	public ResponseEntity<ResponseDTO> saveAddress(@RequestBody AddressDTO addressDTO,
			@RequestParam String mobileNumber) {
		ResponseDTO response = userService.saveAddress(mobileNumber.trim(), addressDTO);
		return ResponseEntity.status(response.getStatus()).body(response);
	}
  //.................................Get All Users------------------------------------------------------------------
	@GetMapping(value =GET_ALL_USERS )
	public ResponseEntity<UserResponseDTO> getAllUsers(){
		UserResponseDTO response = userService.getAllUsers();
		return ResponseEntity.status(response.getStatus()).body(response);
	}
     //	--------------------------- Get User By  Id --------------------------------------------------------------
	@GetMapping(value = GET_USER_BY_MOBILENUMBER)
	public ResponseEntity<UserResponseDTO> getUserById(@PathVariable("mobileNumber") String mobileNumber) {
	    try {
	        // Convert String userId to ObjectId
//	        ObjectId objectId = new ObjectId(userId);
//	        	UserResponseDTO response = userService.getUserById(objectId);
	        	UserResponseDTO response = userService.getUserByIdMobileNumber(mobileNumber);
	        return ResponseEntity.status(response.getStatus()).body(response);
	    } catch (IllegalArgumentException e) {
	        UserResponseDTO response = new UserResponseDTO();
	        response.setSucess(false);
	        response.setMessage("Invalid User ID format.");
	        response.setStatus(HttpStatus.BAD_REQUEST.value());
	        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
	    }
	}

   // --------------------------------Delete User By Id--------------------------------------------------------------
	@DeleteMapping(value =DELETE_USER_BY_ID)
	public ResponseEntity<UserResponseDTO> deleteUserById(@PathVariable("userId") String userId) {
		UserResponseDTO response= new UserResponseDTO();
		

	    try {
	        // Convert the String userId to ObjectId
	        ObjectId objectId = new ObjectId(userId);
	        response = userService.deleteUserById(objectId);
	    } catch (IllegalArgumentException e) {
	        // Handle invalid ObjectId format
	    	response.setSucess(false);
	        response.setMessage("Invalid User ID format.");
	        response.setStatus(HttpStatus.BAD_REQUEST.value());
	        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
	    } catch (Exception e) {
	        // Handle unexpected errors
	        response.setSucess(false);
	        response.setMessage("An unexpected error occurred: " + e.getMessage());
	        response.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
	    }

	    return ResponseEntity.status(response.getStatus()).body(response);
	}
//	............................UpDate User.......................................................................
	@PutMapping(value=UPDATE_USER)
	public ResponseEntity<UserResponseDTO> updateUser(@PathVariable String id, @RequestBody @Valid UserUpdateDTO userDTO) {
		ObjectId objectId = new ObjectId(id); // Convert String to ObjectId
	    // Call service method to update the userO
		UserResponseDTO response = userService.upDateUser(objectId, userDTO);
	   
	    // Return ResponseEntity with ResponseDTO
	    return ResponseEntity.status(response.getStatus()).body(response);
	}
//	............................UpDate User Address.......................................................................
	@PutMapping(value=UPDATE_USER_ADDRESS)
	public ResponseEntity<UserResponseDTO> updateUserAddress(@PathVariable String id, @RequestBody @Valid UserUpdateDTO userDTO) {
		ObjectId objectId = new ObjectId(id); // Convert String to ObjectId
	    // Call service method to update the user
		UserResponseDTO response = userService.upDateUserAddress(objectId, userDTO);
	   
	    // Return ResponseEntity with ResponseDTO
	    return ResponseEntity.status(response.getStatus()).body(response);
	}
//	..............Filter by gender and city..........................................................................
	@GetMapping(value=USER_FILTER_CITY_OR_GENDER)
	public ResponseEntity<?> filterUsersByCityOrGender(
	        @RequestParam(required = false) String city,
	        @RequestParam(required = false) String gender) {

	    UserResponseDTO response = userService.getUsersByCityAndGender(city, gender);
	    return ResponseEntity.status(response.getStatus()).body(response);
	}



}
