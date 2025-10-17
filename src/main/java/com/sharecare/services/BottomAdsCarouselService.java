package com.sharecare.services;

import java.util.Optional;
import org.springframework.stereotype.Service;
import com.sharecare.dto.BottomAdsCarouselDTO;

@Service
public interface BottomAdsCarouselService {
    
    BottomAdsCarouselDTO createImage(BottomAdsCarouselDTO imageDTO);
    
    Iterable<BottomAdsCarouselDTO> getAllImages();
    
    Optional<BottomAdsCarouselDTO> getImageById(String carouselId);
    
    Optional<BottomAdsCarouselDTO> updateImage(String carouselId, BottomAdsCarouselDTO imageDTO);
    
    String deleteImage(String carouselId);
}
