package com.sharecare.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.sharecare.entity.CountersForUserId;

public interface CountersForUserIdRepository extends MongoRepository<CountersForUserId, String> {
}