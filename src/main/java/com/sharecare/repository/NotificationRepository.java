package com.sharecare.repository;

import java.util.List;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import com.sharecare.entity.Notification;

public interface NotificationRepository extends MongoRepository<Notification, String> {

	@Query("{ 'donorIds': { $in: [?0] } }")  // Also works for checking within the array
	List<Notification> findByDonorId(String donorId);

    @Query("{ 'requesterMobileNumber' : ?0 }")
    List<Notification> findByRequesterMobileNumber(String requesterMobileNumber);

    @Query("{ 'donorIds': { $in: [?0] } }")
    List<Notification> findByDonorId(ObjectId donorId);

   
    @Query("{ 'donorIds': ?0, 'type': ?1 }")
    List<Notification> findByDonorIdAndType(String donorId, String type);

	  
}
