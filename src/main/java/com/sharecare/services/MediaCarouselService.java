package com.sharecare.services;

import java.util.Optional;

import com.sharecare.dto.MediaCarouselDTO;

public interface MediaCarouselService {
	
    MediaCarouselDTO createMedia(MediaCarouselDTO mediaDTO);
    
    Iterable<MediaCarouselDTO> getAllMedia();
    
    Optional<MediaCarouselDTO> getMediaById(String carouselId);
    
    Optional<MediaCarouselDTO> updateMedia(String carouselId, MediaCarouselDTO mediaDTO);
    
    String deleteMedia(String carouselId);
}