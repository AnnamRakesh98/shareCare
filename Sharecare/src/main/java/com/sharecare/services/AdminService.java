package com.sharecare.services;

import org.bson.types.ObjectId;

import com.sharecare.dto.AdminApiLoginResponseDTO;
import com.sharecare.dto.AdminDTO;
import com.sharecare.dto.AdminResponseDTO;


public interface AdminService {

	//ADMIN
	
	public void adminRegister(AdminDTO adminDTO);
		
	public AdminApiLoginResponseDTO adminLogin(String userName,String password);
	
	public AdminResponseDTO getAllAdmins();
	
	public AdminResponseDTO getAdminById(ObjectId id);
	
}
