package com.sharecare.services;

import java.util.List;
import java.util.Optional;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sharecare.dto.AdminApiLoginResponseDTO;
import com.sharecare.dto.AdminDTO;
import com.sharecare.dto.AdminResponseDTO;
import com.sharecare.entity.Admin;
import com.sharecare.exceptions.AdminAlreadyExistsException;
import com.sharecare.repository.AdminRepository;

@Service
public class AdminServiceImpl implements AdminService {
	@Autowired
	private AdminRepository adminRepository;

//.......................Method for Login.......................
	@Override
	public AdminApiLoginResponseDTO adminLogin(String userName, String password) {
	    Optional<Admin> adminOptional = adminRepository.findByUserName(userName);
	    
	    if (adminOptional.isEmpty()) {
	        // Username not found
	        return new AdminApiLoginResponseDTO(false, "Invalid username", 400);
	    }

	    Admin admin = adminOptional.get();

	    if (!admin.getPassword().equals(password)) {
	        // Password mismatch
	        return new AdminApiLoginResponseDTO(false, "Invalid password", 400);
	    }

	    // Successful login
	    return new AdminApiLoginResponseDTO(true, "Login Successful", 200);
	}
//	----------------------------------------------GetAdminById------------------------

	@Override
	public AdminResponseDTO getAdminById(ObjectId id) {
		try {
			Optional<Admin> adminOptional = adminRepository.findById(id);
			if(adminOptional.isEmpty()) {
				// Return a response indicating admin not found
				return new AdminResponseDTO(false,null,"Admin Not Found",404);
				
			}
			  // Return a success response
			return new AdminResponseDTO(true,adminOptional.get(),"Admin retrieved Successfully",200);
		} catch(Exception e) {
			 // Handle unexpected exceptions
			 return new AdminResponseDTO(false,null,"Error retrieving admin : " +e.getMessage(),500);
			
		}
  }

       //.......................Method for getAllAdmins.......................
	@Override
	public AdminResponseDTO getAllAdmins() {
		try {
			// Fetch all admins from the repository
			List<Admin> admins = adminRepository.findAll();
			if (admins.isEmpty()) {
				// Return a response with no content
				return new AdminResponseDTO(false, null, "No admins found", 404);
			}
			// Return a success response
			return new AdminResponseDTO(true, admins, "Admins retrieved successfully", 200);
		} catch (Exception e) {
			// Handle unexpected exceptions and return an error response
			return new AdminResponseDTO(false, null, "Error retrieving admins: " + e.getMessage(),500);
		}
	}

//..................................................Method for Login ................................................. 

	@Override
	public void adminRegister(AdminDTO adminDTO) {
		// Check if an admin with the same userName already exists
		Optional<Admin> existingAdmin = adminRepository.findByUserName(adminDTO.getUserName());
		if (existingAdmin.isPresent()) {
			throw new AdminAlreadyExistsException("Username is already exists");
		}

		// Create and save a new admin
		Admin admin = new Admin();
		admin.setId(adminDTO.getId());
		admin.setUserName(adminDTO.getUserName());
		admin.setPassword(adminDTO.getPassword());
		adminRepository.save(admin);
	}
}
