package com.sharecare.services;

import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Optional;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sharecare.dto.ReceiverCarouselDTO;
import com.sharecare.entity.ReceiverCarousel;
import com.sharecare.repository.ReceiverCarouselRepository;

@Service
public class ReceiverCarouselServiceImpl implements ReceiverCarouselService {

    @Autowired
    private ReceiverCarouselRepository receiverCarouselRepository;

    @Override
    public ReceiverCarouselDTO createImage(ReceiverCarouselDTO imageDTO) {
        ReceiverCarousel image = new ReceiverCarousel();
        image.setCarouselPicture(Base64.getDecoder().decode(imageDTO.getCarouselPicture()));
        receiverCarouselRepository.save(image);
        
        ReceiverCarouselDTO responseDTO = new ReceiverCarouselDTO();
        responseDTO.setCarouselId(image.getCarouselId().toHexString());
        responseDTO.setCarouselPicture(Base64.getEncoder().encodeToString(image.getCarouselPicture()));
        
        return responseDTO;
    }

    @Override
    public List<ReceiverCarouselDTO> getAllImages() {
        List<ReceiverCarouselDTO> imageDTOs = new ArrayList<>();
        for (ReceiverCarousel image : receiverCarouselRepository.findAll()) {
            ReceiverCarouselDTO dto = new ReceiverCarouselDTO();
            dto.setCarouselId(image.getCarouselId().toHexString());
            dto.setCarouselPicture(Base64.getEncoder().encodeToString(image.getCarouselPicture()));
            imageDTOs.add(dto);
        }
        return imageDTOs;
    }

    @Override
    public Optional<ReceiverCarouselDTO> getImageById(String carouselId) {
        return receiverCarouselRepository.findById(new ObjectId(carouselId)).map(image -> {
            ReceiverCarouselDTO dto = new ReceiverCarouselDTO();
            dto.setCarouselId(image.getCarouselId().toHexString());
            dto.setCarouselPicture(Base64.getEncoder().encodeToString(image.getCarouselPicture()));
            return dto;
        });
    }

    @Override
    public Optional<ReceiverCarouselDTO> updateImage(String carouselId, ReceiverCarouselDTO imageDTO) {
        return receiverCarouselRepository.findById(new ObjectId(carouselId)).map(image -> {
            image.setCarouselPicture(Base64.getDecoder().decode(imageDTO.getCarouselPicture()));
            ReceiverCarousel updatedImage = receiverCarouselRepository.save(image);
            
            ReceiverCarouselDTO responseDTO = new ReceiverCarouselDTO();
            responseDTO.setCarouselId(updatedImage.getCarouselId().toHexString());
            responseDTO.setCarouselPicture(Base64.getEncoder().encodeToString(updatedImage.getCarouselPicture()));
            
            return responseDTO;
        });
    }

    @Override
    public String deleteImage(String carouselId) {
        if (receiverCarouselRepository.existsById(new ObjectId(carouselId))) {
            receiverCarouselRepository.deleteById(new ObjectId(carouselId));
            return "Delete successful";
        }
        return "Data not found";
    }
}
