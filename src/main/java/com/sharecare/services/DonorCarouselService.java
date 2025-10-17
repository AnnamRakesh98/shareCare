package com.sharecare.services;

import java.util.Optional;
import org.springframework.stereotype.Service;
import com.sharecare.dto.DonorCarouselDTO;

@Service
public interface DonorCarouselService {
    
    DonorCarouselDTO createImage(DonorCarouselDTO imageDTO);
    
    Iterable<DonorCarouselDTO> getAllImages();
    
    Optional<DonorCarouselDTO> getImageById(String carouselId);
    
    Optional<DonorCarouselDTO> updateImage(String carouselId, DonorCarouselDTO imageDTO);
    
    String deleteImage(String carouselId);
}
