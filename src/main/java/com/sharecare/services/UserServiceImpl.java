package com.sharecare.services;

import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

import org.bson.types.ObjectId;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.sharecare.dto.AddressDTO;
import com.sharecare.dto.BloodRequestDTO;
import com.sharecare.dto.ResponseDTO;
import com.sharecare.dto.UserDTO;
import com.sharecare.dto.UserResponseDTO;
import com.sharecare.dto.UserResponseQuestionaryDTO;
import com.sharecare.dto.UserUpdateDTO;
import com.sharecare.entity.Address;
import com.sharecare.entity.BloodRequest;
import com.sharecare.entity.User;
import com.sharecare.repository.UserRepository;
import com.sharecare.utils.OtpUtil;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Valid;
import jakarta.validation.Validator;

@Service
public class UserServiceImpl implements UserService {
	@Autowired
	private UserRepository userRepository;
	@Autowired
	NotificationService notificationService;
	@Autowired
	private UserIdGeneratorService userIdGeneratorService;
	@Autowired
	private Validator validator;

	@Value("${fast2sms.api.key}")
	private String fast2smsApiKey;

	private Map<String, Instant> otpLastSentTime = new ConcurrentHashMap<>();
	private Map<String, String> generatedOtps = new HashMap<>();
	private Map<String, UserDTO> temporaryUsers = new HashMap<>();
	private static final int OTP_COOLDOWN_SECONDS = 60;

//..................................Method for SignUpOr SignIn.......................................................
	@Override
	public ResponseDTO signInOrSignUp(String fullName, String mobileNumber, HttpSession session) {
		ResponseDTO response = new ResponseDTO();
		// Capitalize the first letter of the full name and make the rest lowercase
		// Capitalize the first letter of the full name if it's not capitalized
//	    if (!fullName.matches("^[A-Z][a-zA-Z\\s]*$")) {
//	        return createErrorResponse(response, "Full name must start with a capital letter and contain only letters and spaces.");
//	    }
		// Create and trim the CustomerDTO
		String captalizedfullName = capitalizeFullName(fullName);
		UserDTO userDTO = new UserDTO();
		userDTO.setFullName(captalizedfullName);
		userDTO.setMobileNumber(mobileNumber);
		userDTO.trimFields();

		// Validate input fields

		if (!isValidFullName(userDTO.getFullName())) {
			return createErrorResponse(response, "Full name is required and must contain only letters and spaces.");
		}
		if (!isValidMobileNumber(userDTO.getMobileNumber())) {
			return createErrorResponse(response, "A valid mobile number is required (10 digits only).");
		}

		// Convert mobileNumber from String to long
		long mobileNumberLong = Long.parseLong(userDTO.getMobileNumber());
		Optional<User> existingCustomerOpt = userRepository.findByMobileNumber(mobileNumberLong);
		if (existingCustomerOpt.isPresent()) {
			return handleExistingCustomer(existingCustomerOpt.get(), mobileNumberLong, session, response);
		} else {
			response.setMessage(requestOtp(userDTO.getMobileNumber(), userDTO.getFullName(), session).getMessage()
					+ " You need to complete your registration. Please verify your OTP.");
			response.setBasicDetailsCompleted(false);
			response.setRegistrationCompleted(false);
			response.setStatus(HttpStatus.OK.value());
			response.setSuccess(true);
		}
		return response;
	}

//.................................Method for captalize fullName........................
	private String capitalizeFullName(String fullName) {
		if (fullName == null || fullName.isEmpty()) {
			return fullName;
		}

		String[] words = fullName.split(" ");
		StringBuilder capitalizeFullName = new StringBuilder();
		for (String word : words) {
			if (!word.isEmpty()) {
				capitalizeFullName.append(word.substring(0, 1).toUpperCase()).append(word.substring(1).toLowerCase())
						.append(" ");
			}
		}
		return capitalizeFullName.toString().trim();
	}
//	..............................Method For Handle Existing Users........................................................................

	private ResponseDTO handleExistingCustomer(User existingCustomer, long mobileNumber, HttpSession session,
			ResponseDTO response) {
		response.setMessage(
				requestOtp(String.valueOf(mobileNumber), existingCustomer.getFullName(), session).getMessage()
						+ (existingCustomer.isRegistrationCompleted()
								? " You are already registered. Please verify your OTP to log in."
								: " You have an incomplete registration. Please verify your OTP to continue."));
		response.setRegistrationCompleted(existingCustomer.isRegistrationCompleted());
		response.setStatus(HttpStatus.OK.value());
		response.setSuccess(existingCustomer.isRegistrationCompleted()); // Reflect registration status

		return response;
	}

//	...................................Method For Request Otp..................................................................................
	@Override
	public ResponseDTO requestOtp(String mobileNumber, String fullName, HttpSession session) {
		ResponseDTO response = new ResponseDTO();

		// Validate mobile number
		if (!isValidMobileNumber(mobileNumber)) {
			return createErrorResponse(response, "A valid mobile number is required.");
		}

		Instant now = Instant.now();
		Instant lastSentTime = otpLastSentTime.get(mobileNumber);

		// Check OTP cooldown
		if (lastSentTime != null && now.isBefore(lastSentTime.plusSeconds(OTP_COOLDOWN_SECONDS))) {
			long secondsLeft = OTP_COOLDOWN_SECONDS - (now.getEpochSecond() - lastSentTime.getEpochSecond());
			return createErrorResponse(response,
					"Please wait " + secondsLeft + " seconds before requesting a new OTP.");
		}

		// Generate and send OTP
		String otp = OtpUtil.generateOtp();
		boolean sentSuccessfully = sendOtpToMobile(mobileNumber, otp);
		if (!sentSuccessfully) {
			return createErrorResponse(response,
					"Failed to send OTP due to provider restrictions. Please wait and try again.");
		}

		generatedOtps.put(mobileNumber, otp);
		otpLastSentTime.put(mobileNumber, now);

		// Store temporary customer data
		UserDTO tempUser = new UserDTO();
		tempUser.setFullName(fullName);
		tempUser.setMobileNumber(mobileNumber);
		temporaryUsers.put(mobileNumber, tempUser);

		session.setAttribute("mobileNumber", mobileNumber);
		response.setMessage("OTP sent successfully. Please verify your OTP.");
		response.setBasicDetailsCompleted(false);
		response.setRegistrationCompleted(false);
		response.setStatus(HttpStatus.OK.value());
		response.setSuccess(true); // Registration not yet complete

		return response;
	}

//	..................................Method for Verify OTP...................................................................... 
	@Override
	public ResponseDTO verifyOtp(String enteredOtp, String mobileNumber, HttpSession session) {
		ResponseDTO response = new ResponseDTO();

		// Validate mobile number
		if (!isValidMobileNumber(mobileNumber)) {
			return createErrorResponse(response, "A valid mobile number is required.");
		}

		String generatedOtp = generatedOtps.get(mobileNumber);
		Instant otpSentTime = otpLastSentTime.get(mobileNumber);

		if (generatedOtp == null || otpSentTime == null) {
			return createErrorResponse(response, "No OTP found for this mobile number.");
		}

		Instant now = Instant.now();
		if (now.isAfter(otpSentTime.plusSeconds(OTP_COOLDOWN_SECONDS))) {
			generatedOtps.remove(mobileNumber);
			otpLastSentTime.remove(mobileNumber);
			return createErrorResponse(response, "OTP has expired. Please request a new OTP.");
		}

		if (enteredOtp.equals(generatedOtp)) {
			generatedOtps.remove(mobileNumber);
			otpLastSentTime.remove(mobileNumber);
			handleOtpSuccess(mobileNumber, response);
		} else {
			return createErrorResponse(response, "Invalid OTP.");
		}

		return response;
	}

//	 ..............................Method for Handle Success OTP..............................................
	private void handleOtpSuccess(String mobileNumber, ResponseDTO response) {
		Optional<User> existingUserOpt = userRepository.findByMobileNumber(Long.parseLong(mobileNumber));
		if (existingUserOpt.isPresent()) {
			User existingUser = existingUserOpt.get();
			response.setMessage(
					"OTP verified successfully. " + (existingUser.isRegistrationCompleted() ? "You are now logged in."
							: "You can now complete the remaining registration details."));
			response.setRegistrationCompleted(existingUser.isRegistrationCompleted());
			response.setStatus(HttpStatus.OK.value());
		} else {
			UserDTO tempUser = temporaryUsers.get(mobileNumber);
			if (tempUser != null) {
				User userEntity = new User();
				userEntity.setFullName(tempUser.getFullName());
				userEntity.setMobileNumber(Long.parseLong(tempUser.getMobileNumber()));
				response.setBasicDetailsCompleted(false);
				userEntity.setRegistrationCompleted(false);
				userRepository.save(userEntity);
				temporaryUsers.remove(mobileNumber);
				response.setMessage(
						"OTP verification successful. You can now complete the remaining registration details.");
				response.setRegistrationCompleted(false);
				response.setStatus(HttpStatus.OK.value());
				response.setSuccess(true);
			} else {
				response.setMessage("No registration in progress for this mobile number.");
				response.setBasicDetailsCompleted(false);
				response.setRegistrationCompleted(false);
				response.setStatus(HttpStatus.BAD_REQUEST.value());
			}
		}
	}

//	..............................Method for Resend OTP............................................................ 
	@Override
	public ResponseDTO resendOtp(String mobileNumber, HttpSession session) {
		ResponseDTO response = new ResponseDTO();

		// Validate mobile number
		if (!isValidMobileNumber(mobileNumber)) {
			return createErrorResponse(response, "A valid mobile number is required.");
		}

		UserDTO tempCustomer = temporaryUsers.get(mobileNumber);
		if (tempCustomer == null) {
			return createErrorResponse(response, "No registration in progress for this mobile number.");
		}

		String otpResponseMessage = requestOtp(mobileNumber, tempCustomer.getFullName(), session).getMessage();
		response.setMessage(otpResponseMessage);
		response.setBasicDetailsCompleted(false);
		response.setRegistrationCompleted(false);
		response.setStatus(HttpStatus.OK.value());
		response.setSuccess(true);
		return response;
	}

	@Override
	public ResponseDTO completeRegistration(String mobileNumber, UserDTO userDTO) {
		ResponseDTO response = new ResponseDTO();

		try {
			if (mobileNumber == null || mobileNumber.trim().isEmpty()) {
				return createErrorResponse(response, "Mobile number is required.");
			}

			if (userDTO == null) {
				return createErrorResponse(response, "User details are required.");
			}

			mobileNumber = mobileNumber.trim();

			// Validate Mobile Number
			if (!isValidMobileNumber(mobileNumber)) {
				return createErrorResponse(response, "Invalid mobile number format.");
			}

			// Trim input fields
			userDTO.trimFields();

			// Field Validations
			if (!isValidFullName(userDTO.getFullName())) {
				return createErrorResponse(response, "Full name must contain only letters and spaces.");
			}

			if (!isValidGender(userDTO.getGender())) {
				return createErrorResponse(response, "Gender must be 'Male', 'Female', or 'Other'.");
			}

			if (!isValidBloodGroup(userDTO.getBloodType())) {
				return createErrorResponse(response, "Blood group must be A+, A-, B+, etc.");
			}

			if (userDTO.getAge() < 13 || userDTO.getAge() > 100) {
				return createErrorResponse(response, "Age must be between 13 and 100.");
			}

			if (!isValidEmail(userDTO.getEmailId())) {
				return createErrorResponse(response, "Invalid email format.");
			}

			if (userDTO.getHeight() == null || userDTO.getHeight() < 50 || userDTO.getHeight() > 250) {
				return createErrorResponse(response, "Height must be between 50 cm and 250 cm.");
			}

			if (userDTO.getWeight() == null || userDTO.getWeight() < 20 || userDTO.getWeight() > 300) {
				return createErrorResponse(response, "Weight must be between 20 kg and 300 kg.");
			}

			if (!userDTO.isConsentToDonate()) {
				return createErrorResponse(response, "Consent to donate is required.");
			}

			if (userDTO.getEmergencyContact() == null || !userDTO.getEmergencyContact().matches("^\\d{10}$")) {
				return createErrorResponse(response, "Valid emergency contact (10-digit number) is required.");
			}

			if (userDTO.getDiabeticStatus() == null || userDTO.getDiabeticStatus().trim().isEmpty()) {
				return createErrorResponse(response, "Diabetic status is required.");
			}

			if (userDTO.getHivAidsStatus() == null || userDTO.getHivAidsStatus().trim().isEmpty()) {
				return createErrorResponse(response, "HIV/AIDS status is required.");
			}

			// Find the user by mobile number
			Optional<User> existingUserOpt = userRepository.findByMobileNumber(Long.parseLong(mobileNumber));
			if (existingUserOpt.isEmpty()) {
				return createErrorResponse(response, "No registration in progress for this mobile number.");
			}

			// Update User Details
			User existingUser = existingUserOpt.get();
			String userId = userIdGeneratorService.generateUserId();
			existingUser.setUserId(userId);
			existingUser.setFullName(capitalizeFullName(userDTO.getFullName()));
			existingUser.setDateOfBirth(userDTO.getDateOfBirth());
			existingUser.setGender(userDTO.getGender());
			existingUser.setBloodType(userDTO.getBloodType());
			existingUser.setAge(userDTO.getAge());
			existingUser.setEmailId(userDTO.getEmailId());
			existingUser.setHeight(userDTO.getHeight());
			existingUser.setWeight(userDTO.getWeight());

			// Encode Profile Picture Before Saving
			if (userDTO.getProfilepic() != null && !userDTO.getProfilepic().trim().isEmpty()) {
				existingUser.setProfilepic(Base64.getEncoder().encodeToString(userDTO.getProfilepic().getBytes()));
			}

			// Set Additional Medical Information
			existingUser.setMedicalConditions(Optional.ofNullable(userDTO.getMedicalConditions()).orElse(null));
			existingUser.setAllergies(Optional.ofNullable(userDTO.getAllergies()).orElse(null));
			existingUser.setBloodPressure(Optional.ofNullable(userDTO.getBloodPressure()).orElse(null));
			existingUser.setDiabeticStatus(userDTO.getDiabeticStatus());
			existingUser.setHivAidsStatus(userDTO.getHivAidsStatus());
			existingUser.setCurrentMedications(Optional.ofNullable(userDTO.getCurrentMedications()).orElse(null));
			existingUser.setEmergencyContact(userDTO.getEmergencyContact());
			existingUser.setVaccinationStatus(Optional.ofNullable(userDTO.getVaccinationStatus()).orElse(null));
			existingUser.setPreviousDonations(Optional.ofNullable(userDTO.getPreviousDonations()).orElse(null));
			existingUser.setBasicDetailsCompleted(true);
			existingUser.setConsentToDonate(userDTO.isConsentToDonate());
			existingUser.setProfilepic(userDTO.getProfilepic());
              existingUser.setRewardPoints(userDTO.getRewardPoints());
			existingUser.setReferralCode(userDTO.getReferralCode());

			// Save User to Repository
			userRepository.save(existingUser);

			// Decode Profile Picture for Debugging (if needed)
			if (existingUser.getProfilepic() != null && !existingUser.getProfilepic().trim().isEmpty()) {
				String decodedProfilePic = new String(Base64.getDecoder().decode(existingUser.getProfilepic()));
				System.out.println("Decoded Profile Pic: " + decodedProfilePic);
			}

			// Set Success Response
			response.setMessage(existingUser.isRegistrationCompleted()
					? "Basic details completed successfully for " + existingUser.getFullName() + "."
					: "Basic details updated successfully for " + existingUser.getFullName() + ".");

			response.setBasicDetailsCompleted(true);
			response.setRegistrationCompleted(false);
			response.setStatus(HttpStatus.OK.value()); //
			response.setSuccess(true);

		} catch (Exception e) {
			response.setSuccess(false);
			response.setMessage("An unexpected error occurred: " + e.getMessage());
			response.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value()); //
		}

		return response;
	}

//	...................Method For Save Address....................................................................
	@Override
	public ResponseDTO saveAddress(String mobileNumber, @Valid AddressDTO addressDTO) {
		ResponseDTO response = new ResponseDTO();

		// Validate mobile number
		if (!isValidMobileNumber(mobileNumber)) {
			return createErrorResponse(response, "A valid mobile number is required.");
		}

		Optional<User> existingUserOpt = userRepository.findByMobileNumber(Long.parseLong(mobileNumber));
		if (existingUserOpt.isEmpty()) {
			return createErrorResponse(response, "User is not found.");
		}

		// Validate the addressDTO
		Set<ConstraintViolation<AddressDTO>> violations = validator.validate(addressDTO);
		if (!violations.isEmpty()) {
			String errorMessage = violations.stream().map(ConstraintViolation::getMessage)
					.collect(Collectors.joining(", "));
			return createErrorResponse(response, errorMessage);
		}

		// Trim the address fields
		addressDTO.trimFields();
		User existingUser = existingUserOpt.get();
		// addressDTO.setId(existingCustomer.getId());
		// AddressDTO addressDTO = new AddressDTO();
		Address address = mapToAddressEntity(addressDTO);

		if (existingUser.getAddresses() == null) {
			existingUser.setAddresses(new ArrayList<>());
		}

		existingUser.getAddresses().add(address);
		userRepository.save(existingUser);

		if (!existingUser.isRegistrationCompleted()) {
			existingUser.setRegistrationCompleted(true);
			userRepository.save(existingUser);
			response.setMessage("Address saved and registration completed successfully.");
			response.setRegistrationCompleted(true);
			response.setStatus(HttpStatus.OK.value());
			response.setSuccess(true);
		} else {
			response.setMessage("Address saved successfully.");
			response.setRegistrationCompleted(true);
			response.setStatus(HttpStatus.OK.value());
			response.setSuccess(true);
		}

		return response;
	}

	private List<Address> convertToAddresses(List<AddressDTO> addressDTOs) {
		return addressDTOs.stream().map(this::mapToAddressEntity).collect(Collectors.toList());
	}

//	...................Method For Validate Mobile Number...........................................................
	private boolean isValidMobileNumber(String mobileNumber) {
		return mobileNumber.matches("^\\d{10}$");
	}

//	...................Method For Validate fullName...........................................................
	private boolean isValidFullName(String fullName) {
		return fullName != null && !fullName.trim().isEmpty() && fullName.matches("^[A-Za-z\\s]+$");
	}

//	...................Method For Validate Email...........................................................
	private boolean isValidEmail(String emailId) {
		if (emailId == null)
			return false;
		return emailId.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
	}

//	...................Method For Validate Gender...........................................................
	private boolean isValidGender(String gender) {
		return gender != null && !gender.isEmpty() && (gender.equals("Male") || gender.equalsIgnoreCase("Female"));
	}

//	...................Method For Validate BloodGrup...........................................................
	private boolean isValidBloodGroup(String bloodGroup) {
		return bloodGroup != null && !bloodGroup.isEmpty();
	}

//	...................Method For CreateErrorResponse...........................................................
	private ResponseDTO createErrorResponse(ResponseDTO response, String message) {
		response.setMessage(message);
		response.setRegistrationCompleted(false);
		response.setStatus(HttpStatus.BAD_REQUEST.value());
		return response;
	}
//............................Map to Address ...................................................................

	private Address mapToAddressEntity(AddressDTO addressDTO) {
		Address address = new Address();
		address.setHouseNo(addressDTO.getHouseNo());
		address.setStreet(addressDTO.getStreet());
		address.setApartment(addressDTO.getApartment());
		address.setCity(addressDTO.getCity());
		address.setState(addressDTO.getState());
		address.setPostalCode(addressDTO.getPostalCode());
		address.setCountry(addressDTO.getCountry());
//		address.setDirection(addressDTO.getDirection());
		address.setLatitude(addressDTO.getLatitude());
		address.setLongitude(addressDTO.getLongitude());

		return address;
	}
//	 ...................................Send OTP to Mobile...................................................................   

	private boolean sendOtpToMobile(String mobileNumber, String otp) {
		String url = "https://www.fast2sms.com/dev/bulkV2";
		String message = "Your OTP is: " + otp;

		HttpHeaders headers = new HttpHeaders();
		headers.set("authorization", fast2smsApiKey);
		headers.setContentType(MediaType.APPLICATION_JSON);

		Map<String, Object> body = new HashMap<>();
		body.put("route", "v3");
		body.put("sender_id", "TXTIND");
		body.put("message", message);
		body.put("language", "english");
		body.put("flash", 0);
		body.put("numbers", String.valueOf(mobileNumber));

		HttpEntity<Map<String, Object>> entity = new HttpEntity<>(body, headers);
		RestTemplate restTemplate = new RestTemplate();

		try {
			ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.POST, entity, String.class);

			if (response.getStatusCode() == HttpStatus.OK) {
				System.out.println("OTP sent successfully to mobile number: " + mobileNumber);
				return true;
			} else {
				System.out.println("Failed to send OTP. Response: " + response.getBody());
				return response.getBody().contains("Spamming detected");
			}
		} catch (Exception e) {
			System.out.println("Error sending OTP: " + e.getMessage());
			return false;
		}

	}

// -------------------------------------Get All Users---------------------------------------------
	@Override
	public UserResponseDTO getAllUsers() {
		UserResponseDTO response = new UserResponseDTO();

		// Retrieve all users from the repository
		List<User> users = userRepository.findAll();

		// Check if the list is empty
		if (users.isEmpty()) {
			response.setMessage("No users found.");
			response.setStatus(HttpStatus.NOT_FOUND.value());
			response.setSucess(false);
			response.setData(null);
			return response;
		}

//        // Map User entities to UserDTOs
//        List<UserDTO> userDTOs = users.stream()
//                                      .map(this::mapToUserDTO)
//                                      .collect(Collectors.toList());

		// Set response details
		response.setMessage("Users retrieved successfully.");
		response.setStatus(HttpStatus.OK.value());
		response.setSucess(true);
		response.setData(users);
		return response;
	}

	@Override
	public UserResponseDTO getUserByIdMobileNumber(String mobileNumber) {
		UserResponseDTO response = new UserResponseDTO();

		// Validate user ID
		if (mobileNumber == null) {
			return createErrorResponse(response, "Mobile Number cannot be null.");
		}

		// Find user by ID
		User user = userRepository.findByMobileNumber(Long.parseLong(mobileNumber)).orElse(null);
		if (user == null) {
			return createErrorResponse(response, "User not found for the given Mobile Number.");
		}

		// Map User entity to UserDTO
		UserDTO userDTO = mapToUserDTO(user);

		// Set response details
		response.setSucess(true);
		response.setMessage("User retrieved successfully.");
		response.setStatus(HttpStatus.OK.value());
		response.setData(userDTO);
		return response;
	}

//------------------------------deleteById---------------------------------------------
	@Override
	public UserResponseDTO deleteUserById(ObjectId userId) {
		UserResponseDTO response = new UserResponseDTO();

		// Validate user ID
		if (userId == null) {
			return createErrorResponse(response, "User ID cannot be null.");
		}

		// Check if user exists
		Optional<User> userOptional = userRepository.findById(userId);
		if (userOptional.isEmpty()) {
			return createErrorResponse(response, "User not found for the given ID.");
		}

		// Delete the user
		try {
			userRepository.deleteById(userId);
			response.setMessage("User deleted successfully.");
			response.setStatus(HttpStatus.OK.value());
			response.setSucess(true);
		} catch (Exception e) {
			response.setMessage("Failed to delete user. Error: " + e.getMessage());
			response.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
			response.setSucess(false);
		}

		return response;
	}

//	 ...................................Update Users................................................................... 
	@Override
	public UserResponseDTO upDateUser(ObjectId id, UserUpdateDTO userDTO) {
		UserResponseDTO response = new UserResponseDTO();
		try {
			// Check if user exists by ID
			Optional<User> existingUserOpt = userRepository.findById(id);
			if (existingUserOpt.isEmpty()) {
				response.setSucess(false);
				response.setData(null);
				response.setMessage("User Not Found With this ID");
				response.setStatus(HttpStatus.NOT_FOUND.value()); // Use HttpStatus.NOT_FOUND
				return response;
			}

			User existingUser = existingUserOpt.get();

			// Update fields except mobileNumber
			String captalizedfullName = capitalizeFullName(userDTO.getFullName());
			existingUser.setFullName(captalizedfullName);
			existingUser.setMobileNumber(Long.parseLong(userDTO.getMobileNumber()));
			
			existingUser.setGender(userDTO.getGender());
			existingUser.setBloodType(userDTO.getBloodType());
			existingUser.setAge(userDTO.getAge());
			existingUser.setEmailId(userDTO.getEmailId());
			existingUser.setHeight(userDTO.getHeight());
			existingUser.setWeight(userDTO.getWeight());

//			List<Address> addresses = (userDTO.getAddresses() != null) ? convertToAddresses(userDTO.getAddresses())
//					: new ArrayList<>();
//			existingUser.setAddresses(addresses);
//			boolean registrationCompleted = !addresses.isEmpty();
//			existingUser.setRegistrationCompleted(registrationCompleted);
			existingUser.setMedicalConditions(userDTO.getMedicalConditions());
			existingUser.setAllergies(userDTO.getAllergies());
			existingUser.setBloodPressure(userDTO.getBloodPressure());
			existingUser.setDiabeticStatus(userDTO.getDiabeticStatus());
			existingUser.setHivAidsStatus(userDTO.getHivAidsStatus());
			existingUser.setCurrentMedications(userDTO.getCurrentMedications());
			existingUser.setEmergencyContact(userDTO.getEmergencyContact());
			existingUser.setVaccinationStatus(userDTO.getVaccinationStatus());
			existingUser.setPreviousDonations(userDTO.getPreviousDonations());
//			existingUser.setConsentToDonate(userDTO.isConsentToDonate());
			existingUser.setProfilepic(userDTO.getProfilepic());

//			// Map and update the address list
//			if (userDTO.getAddresses() != null) {
//				ModelMapper modelMapper = new ModelMapper();
//				List<Address> addresses1 = userDTO.getAddresses().stream()
//						.map(addressDTO -> modelMapper.map(addressDTO, Address.class)).collect(Collectors.toList());
//				existingUser.setAddresses(addresses1);
//			}

			// Save updated user
			User updatedUser = userRepository.save(existingUser);
			response.setSucess(true);
			response.setData(updatedUser);
			response.setMessage("User Updated Successfully");
			response.setStatus(HttpStatus.OK.value());

			return response;

		} catch (IllegalArgumentException ex) {
			response.setSucess(false);
			response.setMessage("Invalid user ID format.");
			response.setStatus(HttpStatus.BAD_REQUEST.value());
			return response;
		} catch (Exception ex) {
			response.setSucess(false);
			response.setMessage("Error updating user: " + ex.getMessage());
			response.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
			return response;
		}
	}
//------------------Update UserAddress---------------------------------------------------------

	@Override
	public UserResponseDTO upDateUserAddress(ObjectId id, UserUpdateDTO userDTO) {
	    UserResponseDTO response = new UserResponseDTO();
	    try {
	        // Check if user exists by ID
	        Optional<User> existingUserOpt = userRepository.findById(id);
	        if (existingUserOpt.isEmpty()) {
	            response.setSucess(false);
	            response.setData(null);
	            response.setMessage("User Not Found With this ID");
	            response.setStatus(HttpStatus.NOT_FOUND.value());
	            return response;
	        }

	        User existingUser = existingUserOpt.get();

	        // ** Update only the addresses field if provided in request **
	        if (userDTO.getAddresses() != null && !userDTO.getAddresses().isEmpty()) {
	            List<Address> addresses = convertToAddresses(userDTO.getAddresses());
	            existingUser.setAddresses(addresses);
	        }

	        // Save updated user
	        User updatedUser = userRepository.save(existingUser);
	        response.setSucess(true);
	        response.setData(updatedUser);
	        response.setMessage("User Address Updated Successfully");
	        response.setStatus(HttpStatus.OK.value());

	        return response;

	    } catch (IllegalArgumentException ex) {
	        response.setSucess(false);
	        response.setMessage("Invalid user ID format.");
	        response.setStatus(HttpStatus.BAD_REQUEST.value());
	        return response;
	    } catch (Exception ex) {
	        response.setSucess(false);
	        response.setMessage("Error updating user address: " + ex.getMessage());
	        response.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
	        return response;
	    }
	}

	
//----------------------------------------------------------------------------------------------	
	// .......................................City and
	// Gender...............................................................
	@Override
	public UserResponseDTO getUsersByCityAndGender(String city, String gender) {
		List<User> users = null;

		if (city != null && !city.isEmpty() && gender != null && !gender.isEmpty()) {
			// Both parameters provided
			users = userRepository.findByCityAndGender(city, gender);
		} else if (city != null && !city.isEmpty()) {
			// Only city provided
			users = userRepository.findByCityAndGender(city, ""); // Gender is empty for city-only filter
		} else if (gender != null && !gender.isEmpty()) {
			// Only gender provided
			users = userRepository.findByCityAndGender("", gender); // City is empty for gender-only filter
		} else {
			// No parameters provided
			users = userRepository.findAll(); // Return all users if no filter is provided
		}

		UserResponseDTO response = new UserResponseDTO();
		Map<String, Object> responseData = new HashMap<>();
		responseData.put("totalResults", users.size());
		responseData.put("users", users);

		if (users.isEmpty()) {
			response.setSucess(false);
			response.setData(null);
			response.setMessage("Users are not found");
			response.setStatus(HttpStatus.NOT_FOUND.value());
		} else {
			response.setSucess(true);
			response.setData(responseData);
			response.setMessage("Users retrieved successfully");
			response.setStatus(HttpStatus.OK.value());
		}
		return response;
	}

	/**
	 * Maps a User entity to a UserDTO with validation and trimming.
	 */
	private UserDTO mapToUserDTO(User user) {
		if (user == null) {
			return null; // Handle gracefully
		}

		UserDTO userDTO = new UserDTO();
		String captalizedfullName = capitalizeFullName(userDTO.getFullName());
		userDTO.setUserId(user.getUserId());
		userDTO.setFullName(captalizedfullName);
		userDTO.setId(user.getId().toString());
		userDTO.setFullName(user.getFullName());

		userDTO.setMobileNumber(String.valueOf(user.getMobileNumber()));
		userDTO.setDateOfBirth(user.getDateOfBirth());
		userDTO.setGender(user.getGender());
		userDTO.setBloodType(user.getBloodType());
		userDTO.setAge(user.getAge());
		userDTO.setEmailId(user.getEmailId());

		userDTO.setRegistrationCompleted(user.isRegistrationCompleted());
		userDTO.setMedicalConditions(user.getMedicalConditions());
		userDTO.setAllergies(user.getAllergies());

		userDTO.setBloodPressure(user.getBloodPressure());
		userDTO.setDiabeticStatus(user.getDiabeticStatus());
		userDTO.setHivAidsStatus(user.getHivAidsStatus());
		userDTO.setCurrentMedications(user.getCurrentMedications());
		userDTO.setEmergencyContact(user.getEmergencyContact());
		userDTO.setHeight(user.getHeight());
		userDTO.setWeight(user.getWeight());
		userDTO.setVaccinationStatus(user.getVaccinationStatus());
		userDTO.setPreviousDonations(user.getPreviousDonations());
		userDTO.setConsentToDonate(user.isConsentToDonate());
		userDTO.setBloodDonationConsent(user.isBloodDonationConsent());
		userDTO.setBloodDonationCreatedDate(user.getBloodDonationCreatedDate());
		userDTO.setProfilepic(user.getProfilepic());
		userDTO.setRewardPoints(user.getRewardPoints());
		userDTO.setReferralCode(user.getReferralCode());
		userDTO.setBloodDonationStatus(user.isBloodDonationStatus());
		userDTO.setBloodDonationThanksMessage(user.isBloodDonationThanksMessage());
//		userDTO.setIsDonated(user.isDonated());
		
		// Map addresses if available
		if (user.getAddresses() != null) {
			List<AddressDTO> addressDTOs = user.getAddresses().stream().map(this::mapToAddressDTO)
					.collect(Collectors.toList());
			userDTO.setAddresses(addressDTOs);
		}

		// Trim fields in UserDTO
		userDTO.trimFields();

		return userDTO;
	}

	/**
	 * Maps an Address entity to an AddressDTO with trimming.
	 */
	private AddressDTO mapToAddressDTO(Address address) {
		AddressDTO addressDTO = new AddressDTO();
		addressDTO.setHouseNo(address.getHouseNo());
		addressDTO.setStreet(address.getStreet());
		addressDTO.setApartment(address.getApartment());
		addressDTO.setCity(address.getCity());
		addressDTO.setState(address.getState());
		addressDTO.setPostalCode(address.getPostalCode());
		addressDTO.setCountry(address.getCountry());
//        addressDTO.setDirection(address.getDirection());
		addressDTO.setLatitude(address.getLatitude());
		addressDTO.setLongitude(address.getLongitude());

		// Trim fields in AddressDTO
		addressDTO.trimFields();

		return addressDTO;
	}

	/**
	 * Helper method to create error responses.
	 */
	private UserResponseDTO createErrorResponse(UserResponseDTO response, String message) {
		response.setMessage(message);
		response.setStatus(HttpStatus.BAD_REQUEST.value());
		response.setSucess(false);
		return response;
	}

//    ---------------------------eligible to donate blood---------------------------------------------------------------

	@Override
	public String getMobileNumberFromUserDTO(UserDTO userDTO) {
		return userDTO.getMobileNumber();
	}

	@Override
	public long getMobileNumberFromUser(User user) {
		return user.getMobileNumber();
	}

	@Override
	public User findUserByMobileNumber(long mobileNumber) {
		Optional<User> optionalUser = userRepository.findByMobileNumber(mobileNumber);
		return optionalUser.orElse(null);
	}

//--------------------------------Answers the Quations-------------------------------------------
	@Override
	public UserResponseQuestionaryDTO storeEligibilityMessage(String mobileNumber, String message) {
		UserResponseQuestionaryDTO response = new UserResponseQuestionaryDTO();

		try {
			long mobile = Long.parseLong(mobileNumber);
			Optional<User> optionalUser = userRepository.findByMobileNumber(mobile);

			if (optionalUser.isPresent()) {
				User user = optionalUser.get();
				user.setEligibilityMessage(message);

				// Store date and set consent flag if eligible
				if (message.equals("You are eligible to donate blood.")) {
					LocalDate today = LocalDate.now();
					user.setbBoodDonationCreatedDate(today);
					user.setBloodDonationConsent(true);

					// ✅ Convert User to UserDTO before calling sendNotificationToRequester
					UserDTO userDTO = mapToUserDTO(user);

					// ✅ Send notification to requester after questionnaire is completed
					notificationService.sendNotificationToRequester(userDTO);
				} else {
					user.setbBoodDonationCreatedDate(null);
					user.setBloodDonationConsent(false);
				}

				userRepository.save(user);

				response.setSucess(true);
				response.setId(user.getId().toHexString());
				response.setEligibilityMessage(user.getEligibilityMessage());
				response.setStatus(HttpStatus.OK.value());
				response.setBloodDonationConsent(user.isBloodDonationConsent());

				// Include date only if eligible
				if (user.getBloodDonationCreatedDate() != null) {
					response.setDate(user.getBloodDonationCreatedDate());
				}
			} else {
				response.setSucess(false);
				response.setEligibilityMessage("User not found with this mobile number: " + mobileNumber);
				response.setStatus(HttpStatus.NOT_FOUND.value());
			}
		} catch (NumberFormatException e) {
			response.setSucess(false);
			response.setEligibilityMessage("Invalid mobile number format: " + mobileNumber);
			response.setStatus(HttpStatus.BAD_REQUEST.value());
		} catch (Exception e) {
			response.setSucess(false);
			response.setEligibilityMessage("Error occurred while updating user eligibility message: " + e.getMessage());
			response.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
		}
		return response;
	}

//	-------------------------saveBloodRequests-------------------------------------
	@Override
	public ResponseDTO saveBloodRequests(String mobileNumber, List<BloodRequestDTO> bloodRequestDTOs) {
		ResponseDTO response = new ResponseDTO();

		// Validate mobile number
		if (!isValidMobileNumber(mobileNumber)) {
			return createErrorResponse(response, "A valid mobile number is required.");
		}

		Optional<User> existingUserOpt = userRepository.findByMobileNumber(Long.parseLong(mobileNumber));
		if (existingUserOpt.isEmpty()) {
			return createErrorResponse(response, "User not found.");
		}

		User existingUser = existingUserOpt.get();

		// Validate each BloodRequestDTO
		for (BloodRequestDTO bloodRequestDTO : bloodRequestDTOs) {
			Set<ConstraintViolation<BloodRequestDTO>> violations = validator.validate(bloodRequestDTO);
			if (!violations.isEmpty()) {
				String errorMessage = violations.stream().map(ConstraintViolation::getMessage)
						.collect(Collectors.joining(", "));
				return createErrorResponse(response, errorMessage);
			}
		}

		// Convert DTOs to Entity List
		List<BloodRequest> bloodRequests = convertToBloodRequests(bloodRequestDTOs);

		// Ensure the user has a list of blood requests initialized
		if (existingUser.getBloodRequests() == null) {
			existingUser.setBloodRequests(new ArrayList<>());
		}

		// Add new requests to the user's list
		existingUser.getBloodRequests().addAll(bloodRequests);
		userRepository.save(existingUser);

		response.setMessage("Blood requests saved successfully.");
		response.setStatus(HttpStatus.OK.value());
		response.setSuccess(true);
		return response;
	}

	// ---------------------- Helper Methods ------------------------

	private List<BloodRequest> convertToBloodRequests(List<BloodRequestDTO> bloodRequestDTOs) {
		return bloodRequestDTOs.stream().map(this::mapToBloodRequestEntity).collect(Collectors.toList());
	}

	private BloodRequest mapToBloodRequestEntity(BloodRequestDTO bloodRequestDTO) {
		BloodRequest bloodRequest = new BloodRequest();
		bloodRequest.setPatientName(bloodRequestDTO.getPatientName());
		bloodRequest.setPatientAge(bloodRequestDTO.getPatientAge());
		bloodRequest.setBloodGroupNeeded(bloodRequestDTO.getBloodGroupNeeded());
		bloodRequest.setDiseaseDetails(bloodRequestDTO.getDiseaseDetails());
		bloodRequest.setHospitalName(bloodRequestDTO.getHospitalName());
		bloodRequest.setHospitalAddress(bloodRequestDTO.getHospitalAddress());
		bloodRequest.setRequesterName(bloodRequestDTO.getRequesterName());
		bloodRequest.setRequesterContactNumber(bloodRequestDTO.getRequesterContactNumber());
		bloodRequest.setRelationshipToPatient(bloodRequestDTO.getRelationshipToPatient());
		bloodRequest.setNumberOfUnitsNeeded(bloodRequestDTO.getNumberOfUnitsNeeded());
		bloodRequest.setPreferredDonationDate(bloodRequestDTO.getPreferredDonationDate());
		bloodRequest.setBloodNeededTime(bloodRequestDTO.getBloodNeededTime());
		bloodRequest.setReason(bloodRequestDTO.getReason());
		bloodRequest.setCritical(bloodRequestDTO.getCritical());
		bloodRequest.setConsent(bloodRequestDTO.getConsent());
		bloodRequest.setPatientSelfy(bloodRequestDTO.getPatientSelfy());
		bloodRequest.setSupportingDocumentPath(bloodRequestDTO.getSupportingDocumentPath());

		return bloodRequest;
	}
	// ---------------------- Helper Method ------------------------

	private BloodRequestDTO mapToBloodRequestDTO(BloodRequest bloodRequest) {
		if (bloodRequest == null) {
			return null;
		}

		BloodRequestDTO bloodRequestDTO = new BloodRequestDTO();

		bloodRequestDTO.setPatientName(bloodRequest.getPatientName());
		bloodRequestDTO.setPatientAge(bloodRequest.getPatientAge());
		bloodRequestDTO.setBloodGroupNeeded(bloodRequest.getBloodGroupNeeded());
		bloodRequestDTO.setDiseaseDetails(bloodRequest.getDiseaseDetails());
		bloodRequestDTO.setHospitalName(bloodRequest.getHospitalName());
		bloodRequestDTO.setHospitalAddress(bloodRequest.getHospitalAddress());
		bloodRequestDTO.setRequesterName(bloodRequest.getRequesterName());
		bloodRequestDTO.setRequesterContactNumber(bloodRequest.getRequesterContactNumber());
		bloodRequestDTO.setRelationshipToPatient(bloodRequest.getRelationshipToPatient());
		bloodRequestDTO.setNumberOfUnitsNeeded(bloodRequest.getNumberOfUnitsNeeded());
		bloodRequestDTO.setPreferredDonationDate(bloodRequest.getPreferredDonationDate());
		bloodRequestDTO.setSupportingDocumentPath(bloodRequest.getSupportingDocumentPath());

		return bloodRequestDTO;
	}
//	--------------------------------BloodDonation Status--------------------------------------------------------------
	
}