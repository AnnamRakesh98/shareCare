package com.sharecare.repository;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import com.sharecare.entity.ReceiverCarousel;

public interface ReceiverCarouselRepository extends MongoRepository<ReceiverCarousel, ObjectId> {
}
