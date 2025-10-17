package com.sharecare.services;

import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Optional;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.sharecare.dto.BottomAdsCarouselDTO;
import com.sharecare.entity.BottomAdsCarousel;
import com.sharecare.repository.BottomAdsCarouselRepository;

@Service
public class BottomAdsCarouselServiceImpl implements BottomAdsCarouselService {

    @Autowired
    private BottomAdsCarouselRepository imageRepository;

    @Override
    public BottomAdsCarouselDTO createImage(BottomAdsCarouselDTO imageDTO) {
        BottomAdsCarousel image = new BottomAdsCarousel();
        image.setCarouselPicture(Base64.getDecoder().decode(imageDTO.getCarouselPicture()));
        imageRepository.save(image);
        
        BottomAdsCarouselDTO responseDTO = new BottomAdsCarouselDTO();
        responseDTO.setCarouselId(image.getCarouselId().toHexString());
        responseDTO.setCarouselPicture(Base64.getEncoder().encodeToString(image.getCarouselPicture()));
        
        return responseDTO;
    }

    @Override
    public Iterable<BottomAdsCarouselDTO> getAllImages() {
        List<BottomAdsCarouselDTO> imageDTOs = new ArrayList<>();
        for (BottomAdsCarousel image : imageRepository.findAll()) {
            BottomAdsCarouselDTO dto = new BottomAdsCarouselDTO();
            dto.setCarouselId(image.getCarouselId().toHexString());
            dto.setCarouselPicture(Base64.getEncoder().encodeToString(image.getCarouselPicture()));
            imageDTOs.add(dto);
        }
        return imageDTOs;
    }

    @Override
    public Optional<BottomAdsCarouselDTO> getImageById(String carouselId) {
        return imageRepository.findById(new ObjectId(carouselId)).map(image -> {
            BottomAdsCarouselDTO dto = new BottomAdsCarouselDTO();
            dto.setCarouselId(image.getCarouselId().toHexString());
            dto.setCarouselPicture(Base64.getEncoder().encodeToString(image.getCarouselPicture()));
            return dto;
        });
    }

    @Override
    public Optional<BottomAdsCarouselDTO> updateImage(String carouselId, BottomAdsCarouselDTO imageDTO) {
        return imageRepository.findById(new ObjectId(carouselId)).map(image -> {
            image.setCarouselPicture(Base64.getDecoder().decode(imageDTO.getCarouselPicture()));
            BottomAdsCarousel updatedImage = imageRepository.save(image);
            
            BottomAdsCarouselDTO responseDTO = new BottomAdsCarouselDTO();
            responseDTO.setCarouselId(updatedImage.getCarouselId().toHexString());
            responseDTO.setCarouselPicture(Base64.getEncoder().encodeToString(updatedImage.getCarouselPicture()));
            
            return responseDTO;
        });
    }

    @Override
    public String deleteImage(String carouselId) {
        if (imageRepository.existsById(new ObjectId(carouselId))) {
            imageRepository.deleteById(new ObjectId(carouselId));
            return "Delete successful";
        }
        return "Data not found";
    }
}
