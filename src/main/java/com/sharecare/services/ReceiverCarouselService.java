package com.sharecare.services;

import java.util.Optional;
import org.springframework.stereotype.Service;
import com.sharecare.dto.ReceiverCarouselDTO;

@Service
public interface ReceiverCarouselService {
    
    ReceiverCarouselDTO createImage(ReceiverCarouselDTO imageDTO);
    
    Iterable<ReceiverCarouselDTO> getAllImages();
    
    Optional<ReceiverCarouselDTO> getImageById(String carouselId);
    
    Optional<ReceiverCarouselDTO> updateImage(String carouselId, ReceiverCarouselDTO imageDTO);
    
    String deleteImage(String carouselId);
}
