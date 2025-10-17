package com.sharecare.dto;

import com.sharecare.entity.Address;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddressDTO {

	@NotBlank(message = "House number is required and cannot start or end with spaces.")
	private String houseNo;

	@NotBlank(message = "Street is required and cannot start or end with spaces.")
//	@Pattern(regexp = "^[A-Z][a-zA-Z0-9\\s]*$", message = "Street must start with a capital letter and can contain only letters and numbers")
	private String street;
	private String apartment;

	@NotBlank(message = "City is required and cannot start or end with spaces.")
//	@Pattern(regexp = "^[A-Z][a-zA-Z\\s]*$", message = "Street must start with a capital letter and can contain only letters and spaces")
	private String city;

	@NotBlank(message = "State is required and cannot start or end with spaces.")
//	@Pattern(regexp = "^[A-Z][a-zA-Z\\s]*$", message = "Street must start with a capital letter and can contain only letters and spaces")
	private String state;

	@NotBlank(message = "Postal code is required and cannot start or end with spaces.")
//	    @Pattern(regexp = "^\\d{6}$", message = "Postal code must be a 6-digit number.")
	private String postalCode;

	@NotBlank(message = "Country is required and cannot start or end with spaces.")
//	@Pattern(regexp = "^[A-Z][a-zA-Z\\s]*$", message = "Street must start with a capital letter and can contain only letters and spaces")
	private String country;

//	private String direction;
	private Double latitude;
	private Double longitude;
	   public AddressDTO(Address address) {
	        this.houseNo = address.getHouseNo();
	        this.street = address.getStreet();
	        this.apartment = address.getApartment();
	        this.city = address.getCity();
	        this.state = address.getState();
	        this.postalCode = address.getPostalCode();
	        this.country = address.getCountry();
//	        this.direction = address.getDirection();
	        this.latitude = address.getLatitude();
	        this.longitude = address.getLongitude();
	    }

	public void trimFields() {
		this.houseNo = this.houseNo != null ? this.houseNo.trim() : null;
		this.street = this.street != null ? this.street.trim() : null;
		this.city = this.city != null ? this.city.trim() : null;
		this.state = this.state != null ? this.state.trim() : null;
		this.postalCode = this.postalCode != null ? this.postalCode.trim() : null;
		this.country = this.country != null ? this.country.trim() : null;
		this.apartment = this.apartment != null ? this.apartment.trim() : null;
//		this.direction = this.direction != null ? this.direction.trim() : null;
	}

}
