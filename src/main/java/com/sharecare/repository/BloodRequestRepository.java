package com.sharecare.repository;

import java.util.List;
import java.util.Optional;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import com.sharecare.entity.BloodRequest;

@Repository
public interface BloodRequestRepository extends MongoRepository<BloodRequest, ObjectId> {
	@Query("{'$or': [{'bloodRequestId': ?0}, {'mobileNumber': ?1}]}")
	Optional<BloodRequest> findByBloodRequestIdOrMobileNumber(ObjectId bloodRequestId, String mobileNumber);

	@Query("{ 'mobileNumber' : ?0 }")
	List<BloodRequest> findByMobileNumber(long mobileNumber);

	@Query("{ 'requesterContactNumber' : ?0 }")
	List<BloodRequest> findByMobileNumber(String mobileNumber);
}