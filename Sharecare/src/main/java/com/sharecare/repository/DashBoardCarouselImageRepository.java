package com.sharecare.repository;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import com.sharecare.entity.DashBoardCarouselImage;

public interface DashBoardCarouselImageRepository extends MongoRepository<DashBoardCarouselImage, ObjectId> {

}