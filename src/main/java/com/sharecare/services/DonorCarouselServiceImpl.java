package com.sharecare.services;

import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Optional;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sharecare.dto.DonorCarouselDTO;
import com.sharecare.entity.DonorCarousel;
import com.sharecare.repository.DonorCarouselRepository;

@Service
public class DonorCarouselServiceImpl implements DonorCarouselService {

    @Autowired
    private DonorCarouselRepository donorCarouselRepository;

    @Override
    public DonorCarouselDTO createImage(DonorCarouselDTO imageDTO) {
        DonorCarousel image = new DonorCarousel();
        image.setCarouselPicture(Base64.getDecoder().decode(imageDTO.getCarouselPicture()));
        donorCarouselRepository.save(image);
        
        DonorCarouselDTO responseDTO = new DonorCarouselDTO();
        responseDTO.setCarouselId(image.getCarouselId().toHexString());
        responseDTO.setCarouselPicture(Base64.getEncoder().encodeToString(image.getCarouselPicture()));
        
        return responseDTO;
    }

    @Override
    public List<DonorCarouselDTO> getAllImages() {
        List<DonorCarouselDTO> imageDTOs = new ArrayList<>();
        for (DonorCarousel image : donorCarouselRepository.findAll()) {
            DonorCarouselDTO dto = new DonorCarouselDTO();
            dto.setCarouselId(image.getCarouselId().toHexString());
            dto.setCarouselPicture(Base64.getEncoder().encodeToString(image.getCarouselPicture()));
            imageDTOs.add(dto);
        }
        return imageDTOs;
    }

    @Override
    public Optional<DonorCarouselDTO> getImageById(String carouselId) {
        return donorCarouselRepository.findById(new ObjectId(carouselId)).map(image -> {
            DonorCarouselDTO dto = new DonorCarouselDTO();
            dto.setCarouselId(image.getCarouselId().toHexString());
            dto.setCarouselPicture(Base64.getEncoder().encodeToString(image.getCarouselPicture()));
            return dto;
        });
    }

    @Override
    public Optional<DonorCarouselDTO> updateImage(String carouselId, DonorCarouselDTO imageDTO) {
        return donorCarouselRepository.findById(new ObjectId(carouselId)).map(image -> {
            image.setCarouselPicture(Base64.getDecoder().decode(imageDTO.getCarouselPicture()));
            DonorCarousel updatedImage = donorCarouselRepository.save(image);
            
            DonorCarouselDTO responseDTO = new DonorCarouselDTO();
            responseDTO.setCarouselId(updatedImage.getCarouselId().toHexString());
            responseDTO.setCarouselPicture(Base64.getEncoder().encodeToString(updatedImage.getCarouselPicture()));
            
            return responseDTO;
        });
    }

    @Override
    public String deleteImage(String carouselId) {
        if (donorCarouselRepository.existsById(new ObjectId(carouselId))) {
            donorCarouselRepository.deleteById(new ObjectId(carouselId));
            return "Delete successful";
        }
        return "Data not found";
    }
}
