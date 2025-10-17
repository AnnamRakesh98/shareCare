package com.sharecare.repository;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import com.sharecare.entity.MediaCarousel;

public interface MediaCarouselRepository extends MongoRepository<MediaCarousel, ObjectId> {
}
