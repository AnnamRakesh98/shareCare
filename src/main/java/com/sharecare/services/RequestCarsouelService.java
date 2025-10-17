package com.sharecare.services;

import java.util.Optional;

import com.sharecare.dto.RequestCarouselDTO;

public interface RequestCarsouelService {
	RequestCarouselDTO createRequest(RequestCarouselDTO requestDTO);
    Iterable<RequestCarouselDTO> getAllRequests();
    Optional<RequestCarouselDTO> getRequestById(String requestId);
    Optional<RequestCarouselDTO> updateRequest(String requestId, RequestCarouselDTO requestDTO);
    String deleteRequest(String requestId);
}
