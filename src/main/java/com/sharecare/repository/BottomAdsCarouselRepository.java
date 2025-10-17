package com.sharecare.repository;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import com.sharecare.entity.BottomAdsCarousel;

public interface BottomAdsCarouselRepository extends MongoRepository<BottomAdsCarousel, ObjectId> {
}
