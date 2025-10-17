package com.sharecare.repository;

import java.util.Optional;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import com.sharecare.entity.Admin;

public interface AdminRepository extends MongoRepository<Admin, ObjectId>{
	@Query("{ 'userName': ?0, 'password': ?1 }")
	 Optional<Admin> findByUserNameAndPassword(String userName, String password);
	
	 @Query("{ 'userName': ?0 }")
	 Optional<Admin> findByUserName(String userName);
	 
	
}
