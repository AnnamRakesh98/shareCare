package com.sharecare.repository;

import java.util.List;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import com.sharecare.entity.DashboardServiceDonorOrReceiverSubTitles;
@Repository
public interface DashboardServiceDonorOrReceiverSubTitlesRepository extends MongoRepository<DashboardServiceDonorOrReceiverSubTitles, ObjectId> {
    
    // Ensure the method name matches the entity field name exactly
	@Query("{ 'donorOrReceiverId': ?0 }")
    List<DashboardServiceDonorOrReceiverSubTitles> findByDonorOrReceiverId(String donorOrReceiverId);
}
