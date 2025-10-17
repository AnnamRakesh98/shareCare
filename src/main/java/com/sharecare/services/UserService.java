package com.sharecare.services;

import java.util.List;

import org.bson.types.ObjectId;

import com.sharecare.dto.AddressDTO;
import com.sharecare.dto.BloodRequestDTO;
import com.sharecare.dto.ResponseDTO;
import com.sharecare.dto.UserDTO;
import com.sharecare.dto.UserResponseDTO;
import com.sharecare.dto.UserResponseQuestionaryDTO;
import com.sharecare.dto.UserUpdateDTO;
import com.sharecare.entity.BloodRequest;
import com.sharecare.entity.Notification;
import com.sharecare.entity.User;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

public interface UserService {
	ResponseDTO signInOrSignUp(String fullName, String mobileNumber, HttpSession session);

	ResponseDTO requestOtp(String mobileNumber, String fullName, HttpSession session);

	ResponseDTO verifyOtp(String enteredOtp, String mobileNumber, HttpSession session);

	ResponseDTO resendOtp(String mobileNumber, HttpSession session);

	ResponseDTO saveAddress(String mobileNumber, @Valid AddressDTO addressDTO);

	ResponseDTO completeRegistration(String mobileNumber, UserDTO userDTO);

	UserResponseDTO getAllUsers();

	UserResponseDTO getUserByIdMobileNumber(String mobileNumber);
//	UserResponseDTO getUserById(ObjectId userId);

	UserResponseDTO deleteUserById(ObjectId userId);

	UserResponseDTO upDateUser(ObjectId id, UserUpdateDTO userDTO);

	UserResponseDTO upDateUserAddress(ObjectId id, UserUpdateDTO userDTO);

	UserResponseDTO getUsersByCityAndGender(String city, String gender);

	UserResponseQuestionaryDTO storeEligibilityMessage(String mobileNumber, String message);

	String getMobileNumberFromUserDTO(UserDTO userDTO);

	long getMobileNumberFromUser(User user);

	User findUserByMobileNumber(long mobileNumber);

	ResponseDTO saveBloodRequests(String mobileNumber, List<BloodRequestDTO> bloodRequestDTOs);

//	UserResponseQuestionaryDTO storeEligibilityMessage(String mobileNumber, String message, String notificationId);

//	BloodRequest findBloodRequestByUser(User user);

//	Notification findNotificationById(String notificationId);

	

//	List<User> getEligibleDonors(String bloodType);

}