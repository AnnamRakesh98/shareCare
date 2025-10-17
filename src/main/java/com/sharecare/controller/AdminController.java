package com.sharecare.controller;

import static com.sharecare.utils.ShareCareUtils.ADMIN;
import static com.sharecare.utils.ShareCareUtils.ADMIN_GETALLADMINS;
import static com.sharecare.utils.ShareCareUtils.ADMIN_LOGIN;
import static com.sharecare.utils.ShareCareUtils.ADMIN_REGISTER;
import static com.sharecare.utils.ShareCareUtils.GET_ADMIN_BY_ID;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sharecare.dto.AdminApiLoginResponseDTO;
import com.sharecare.dto.AdminApiResponseDTO;
import com.sharecare.dto.AdminDTO;
import com.sharecare.dto.AdminResponseDTO;
import com.sharecare.exceptions.AdminAlreadyExistsException;
import com.sharecare.services.AdminService;

import io.micrometer.common.util.StringUtils;
import jakarta.validation.Valid;

@RestController
@RequestMapping(value = ADMIN)
public class AdminController {
	@Autowired
	AdminService adminService;

        //...............................Admin Registration.............................................//
	@PostMapping(value = ADMIN_REGISTER)
	public ResponseEntity<AdminApiResponseDTO> adminRegister(@Valid @RequestBody AdminDTO adminDTO, BindingResult bindingResult) {
	    if (bindingResult.hasErrors()) {
	        // Return the validation error message
	        String errorMessage = bindingResult.getFieldError().getDefaultMessage();
	        AdminApiResponseDTO response = new AdminApiResponseDTO(errorMessage, HttpStatus.BAD_REQUEST.value());
	        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
	    }

	    try {
	        adminService.adminRegister(adminDTO);
	        AdminApiResponseDTO response = new AdminApiResponseDTO("Admin created Successfully", HttpStatus.CREATED.value());
	        return ResponseEntity.status(HttpStatus.CREATED).body(response);
	    } catch (AdminAlreadyExistsException ex) {
	        AdminApiResponseDTO response = new AdminApiResponseDTO(ex.getMessage(), HttpStatus.CONFLICT.value());
	        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
	    }
	}
 //....................................................GetAllAdmins..........................................
	@GetMapping(value = ADMIN_GETALLADMINS)
	public ResponseEntity<?> getAllAdmins() {
		AdminResponseDTO response = adminService.getAllAdmins();
	    HttpStatus status = response.isSuccess()? HttpStatus.OK:HttpStatus.NOT_FOUND;
	    return ResponseEntity.status(status).body(response);
	}

   //	------------.----------------GetAdminById----------------------------------
	@GetMapping(value = GET_ADMIN_BY_ID)
	public ResponseEntity<AdminResponseDTO> getAdminById(@PathVariable String id){
		ObjectId objcetId=new ObjectId(id);
		AdminResponseDTO response = adminService.getAdminById(objcetId);
		return ResponseEntity.status(response.getStatus()).body(response);
	}
	// ............................ AdminLogin .....................................................//
	@PostMapping(value = ADMIN_LOGIN)
	public ResponseEntity<?> loginAdmin(@RequestBody AdminDTO adminDTO) {
		String userName=adminDTO.getUserName();
		String password=adminDTO.getPassword();
		if(StringUtils.isBlank(userName)) {
			return new ResponseEntity<String>("Please enter username",HttpStatus.BAD_REQUEST);
		}
		else if(StringUtils.isBlank(password)) {
			return new ResponseEntity<String>("Please enter password",HttpStatus.BAD_REQUEST);
		}
		else {
			AdminApiLoginResponseDTO response = adminService.adminLogin(adminDTO.getUserName(), adminDTO.getPassword());
		HttpStatus status = response.isSuccess() ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
		return ResponseEntity.status(status).body(response);
		}

	}
}
