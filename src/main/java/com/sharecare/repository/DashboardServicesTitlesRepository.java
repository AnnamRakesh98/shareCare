package com.sharecare.repository;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.sharecare.entity.DashboardServicesTitles;

@Repository
public interface DashboardServicesTitlesRepository extends MongoRepository<DashboardServicesTitles, ObjectId> {

}