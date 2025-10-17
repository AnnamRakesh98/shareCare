package com.sharecare.services;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.sharecare.dto.DashBoardCarouselImageDTO;

@Service
public interface DashBoardCarouselImageService {

	DashBoardCarouselImageDTO createImage(DashBoardCarouselImageDTO imageDTO);

	Iterable<DashBoardCarouselImageDTO> getAllImages();

	Optional<DashBoardCarouselImageDTO> getImageById(String carouselId);

	Optional<DashBoardCarouselImageDTO> updateImage(String carouselId, DashBoardCarouselImageDTO imageDTO);

	String deleteImage(String carouselId);

}