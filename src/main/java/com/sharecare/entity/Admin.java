package com.sharecare.entity;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.sharecare.utils.ObjectIdSerializer;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document(collection = "Admin")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Admin {
//	Required, Max Length: 50
//	Required, Min Length: 8, Max Length: 50
	@Id
	@JsonSerialize(using = ObjectIdSerializer.class)
	private ObjectId id;
	private String userName;
	private String password;

//	public String getId() {
//		return id;
//	}
//
//	public void setId(String id) {
//		this.id = id;
//	}
//
//	public String getUserName() {
//		return userName;
//	}
//
//	public void setUserName(String userName) {
//		this.userName = userName;
//	}
//
//	public String getPassword() {
//		return password;
//	}
//
//	public void setPassword(String password) {
//		this.password = password;
//	}
//
//	public Admin() {
//		super();
//		// TODO Auto-generated constructor stub
//	}
//
//	public Admin(String id, String userName, String password) {
//		super();
//		this.id = id;
//		this.userName = userName;
//		this.password = password;
//	}

}
