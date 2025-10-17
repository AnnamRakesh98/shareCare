package com.sharecare.repository;

import java.util.List;
import java.util.Optional;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import com.sharecare.entity.User;

@Repository
public interface UserRepository extends MongoRepository<User, ObjectId> {
	public Optional<User> findByMobileNumber(long mobileNumber);

	public Optional<User> findByEmailId(String emailId);

	public List<User> findByfullName(String fullName);
	
	@Query("{ '$and': [ { 'addresses.city': { $regex: ?0, $options: 'i' } }, { 'gender': { $regex: ?1, $options: 'i' } } ] }")
	List<User> findByCityAndGender(String city, String gender);
	
	 List<User> findByBloodType(String bloodType); // Removed consentToDonate
	 List<User> findByBloodDonationStatus(boolean status);

	public Optional<User> findByUserId(String referralCode);

}
