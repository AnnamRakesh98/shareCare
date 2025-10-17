package com.sharecare.repository;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import com.sharecare.entity.DonorCarousel;

public interface DonorCarouselRepository extends MongoRepository<DonorCarousel, ObjectId> {
}
