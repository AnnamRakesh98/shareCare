package com.sharecare.utils;

import com.sharecare.dto.AddressDTO;
import com.sharecare.dto.UserDTO;
import com.sharecare.entity.Address;
import com.sharecare.entity.User;

public class HelperForConversion {

	// Convert UserDTO to User entity
	public static User toEntity(UserDTO userDTO) {
		if (userDTO == null) {
			return null;
		}

		User user = new User();
		user.setMobileNumber(userDTO.getMobileNumber() != null ? Long.parseLong(userDTO.getMobileNumber()) : 0);
		user.setFullName(userDTO.getFullName());
		user.setDateOfBirth(userDTO.getDateOfBirth());
		user.setGender(userDTO.getGender());
		user.setBloodType(userDTO.getBloodType());
		user.setAge(userDTO.getAge());
		user.setEmailId(userDTO.getEmailId());
		
		user.setRegistrationCompleted(userDTO.isRegistrationCompleted());
		user.setMedicalConditions(userDTO.getMedicalConditions());
		user.setAllergies(userDTO.getAllergies());
		user.setBloodPressure(userDTO.getBloodPressure());
		user.setDiabeticStatus(userDTO.getDiabeticStatus());
		user.setHivAidsStatus(userDTO.getHivAidsStatus());
		user.setCurrentMedications(userDTO.getCurrentMedications());
		user.setEmergencyContact(userDTO.getEmergencyContact());
		user.setVaccinationStatus(userDTO.getVaccinationStatus());
		user.setPreviousDonations(userDTO.getPreviousDonations());
		user.setHeight(userDTO.getHeight());
		user.setWeight(userDTO.getWeight());
		user.setConsentToDonate(userDTO.isConsentToDonate());
		
		user.setAddresses(userDTO.getAddresses() != null
				? userDTO.getAddresses().stream().map(HelperForConversion::toEntity).toList()
				: null);

		return user;
	}

	// Convert User entity to UserDTO
	public static UserDTO toDTO(User user) {
		if (user == null) {
			return null;
		}

		UserDTO userDTO = new UserDTO();
		userDTO.setFullName(user.getFullName());
		userDTO.setMobileNumber(String.valueOf(user.getMobileNumber()));
		userDTO.setFullName(user.getFullName());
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
		userDTO.setVaccinationStatus(user.getVaccinationStatus());
		userDTO.setPreviousDonations(user.getPreviousDonations());
		userDTO.setHeight(user.getHeight());
		userDTO.setWeight(user.getWeight());
		userDTO.setConsentToDonate(user.isConsentToDonate());
		userDTO.setAddresses(
				user.getAddresses() != null ? user.getAddresses().stream().map(HelperForConversion::toDTO).toList()
						: null);

		return userDTO;
	}

	private static Address toEntity(AddressDTO addressDTO) {
		if (addressDTO == null) {
			return null;
		}
		Address address = new Address();
		address.setHouseNo(addressDTO.getHouseNo());
		address.setStreet(addressDTO.getStreet());
		address.setCity(addressDTO.getCity());
		address.setState(addressDTO.getState());
		address.setPostalCode(addressDTO.getPostalCode());
		address.setCountry(addressDTO.getCountry());
//		address.setApartment(addressDTO.getApartment());
//		address.setDirection(addressDTO.getDirection());
		address.setLatitude(addressDTO.getLatitude());
		address.setLongitude(addressDTO.getLongitude());
		return address;
	}

	private static AddressDTO toDTO(Address address) {
		if (address == null) {
			return null;
		}
		AddressDTO addressDTO = new AddressDTO();
		addressDTO.setHouseNo(address.getHouseNo());
		addressDTO.setStreet(address.getStreet());
		addressDTO.setCity(address.getCity());
		addressDTO.setState(address.getState());
		addressDTO.setPostalCode(address.getPostalCode());
		addressDTO.setCountry(address.getCountry());
//		addressDTO.setApartment(address.getApartment());
//		addressDTO.setDirection(address.getDirection());
		addressDTO.setLatitude(address.getLatitude());
		addressDTO.setLongitude(address.getLongitude());
		return addressDTO;
	}

}
