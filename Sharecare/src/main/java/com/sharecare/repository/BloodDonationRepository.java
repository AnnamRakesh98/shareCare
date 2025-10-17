package com.sharecare.repository;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import com.sharecare.entity.BloodDonation;

@Repository
public interface BloodDonationRepository extends MongoRepository<BloodDonation, ObjectId> {
	 // Custom query to check for existing donor by mobileNumber or emailAddress
	@Query("{ 'mobileNumber': ?0 }")
	BloodDonation findByMobileNumber(Long mobileNumber);

}