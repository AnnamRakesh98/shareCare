package com.sharecare.services;

import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Optional;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sharecare.dto.RequestCarouselDTO;
import com.sharecare.entity.RequestCarousel;
import com.sharecare.repository.RequestCarouselRepository;



@Service
public class RequestCarosuelServiceImpl implements RequestCarsouelService {

    @Autowired
    private RequestCarouselRepository requestRepository;

    @Override
    public RequestCarouselDTO createRequest(RequestCarouselDTO requestDTO) {
    	RequestCarousel request = new RequestCarousel();
        request.setCarouselPicture(Base64.getDecoder().decode(requestDTO.getCarouselPicture()));
        requestRepository.save(request);

        RequestCarouselDTO responseDTO = new RequestCarouselDTO();
        responseDTO.setCarouselId(request.getCarouselId().toHexString());
        responseDTO.setCarouselPicture(Base64.getEncoder().encodeToString(request.getCarouselPicture()));

        return responseDTO;
    }

    @Override
    public Iterable<RequestCarouselDTO> getAllRequests() {
        List<RequestCarouselDTO> requestDTOs = new ArrayList<>();
        for (RequestCarousel request : requestRepository.findAll()) {
        	RequestCarouselDTO dto = new RequestCarouselDTO();
            dto.setCarouselId(request.getCarouselId().toHexString());
            dto.setCarouselPicture(Base64.getEncoder().encodeToString(request.getCarouselPicture()));
            requestDTOs.add(dto);
        }
        return requestDTOs;
    }

    @Override
    public Optional<RequestCarouselDTO> getRequestById(String requestId) {
        return requestRepository.findById(new ObjectId(requestId)).map(request -> {
        	RequestCarouselDTO dto = new RequestCarouselDTO();
            dto.setCarouselId(request.getCarouselId().toHexString());
            dto.setCarouselPicture(Base64.getEncoder().encodeToString(request.getCarouselPicture()));
            return dto;
        });
    }

    @Override
    public Optional<RequestCarouselDTO> updateRequest(String requestId, RequestCarouselDTO requestDTO) {
        return requestRepository.findById(new ObjectId(requestId)).map(request -> {
            request.setCarouselPicture(Base64.getDecoder().decode(requestDTO.getCarouselPicture()));
            RequestCarousel updatedRequest = requestRepository.save(request);
            RequestCarouselDTO responseDTO = new RequestCarouselDTO();
            responseDTO.setCarouselId(updatedRequest.getCarouselId().toHexString());
            responseDTO.setCarouselPicture(Base64.getEncoder().encodeToString(updatedRequest.getCarouselPicture()));
            return responseDTO;
        });
    }

    @Override
    public String deleteRequest(String requestId) {
        if (requestRepository.existsById(new ObjectId(requestId))) {
            requestRepository.deleteById(new ObjectId(requestId));
            return "Delete successful";
        }
        return "Data not found";
    }
}
