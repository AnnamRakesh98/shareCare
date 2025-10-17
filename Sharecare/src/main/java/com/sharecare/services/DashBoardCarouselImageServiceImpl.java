package com.sharecare.services;

import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Optional;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.sharecare.dto.DashBoardCarouselImageDTO;
import com.sharecare.entity.DashBoardCarouselImage;
import com.sharecare.repository.DashBoardCarouselImageRepository;

@Service
public class DashBoardCarouselImageServiceImpl implements DashBoardCarouselImageService {

	@Autowired
	private DashBoardCarouselImageRepository imageRepository;

	@Override
	public DashBoardCarouselImageDTO createImage(DashBoardCarouselImageDTO imageDTO) {
		DashBoardCarouselImage image = new DashBoardCarouselImage();
		byte[] imageBytes = Base64.getDecoder().decode(imageDTO.getCarouselPicture());
		image.setCarouselPicture(imageBytes);
//		image.setCarouselPictureName(imageDTO.getCarouselPictureName());
//		image.setCarouselPictureType(imageDTO.getCarouselPictureType());
		imageRepository.save(image);

		DashBoardCarouselImageDTO responseDTO = new DashBoardCarouselImageDTO();
		responseDTO.setCarouselId(image.getCarouselId().toHexString());
		responseDTO.setCarouselPicture(Base64.getEncoder().encodeToString(image.getCarouselPicture()));
//		responseDTO.setCarouselPictureName(image.getCarouselPictureName());
//		responseDTO.setCarouselPictureType(image.getCarouselPictureType());

		System.out.println("Data saved successfully");
		return responseDTO;
	}

	@Override
	public Iterable<DashBoardCarouselImageDTO> getAllImages() {
		Iterable<DashBoardCarouselImage> images = imageRepository.findAll();
		List<DashBoardCarouselImageDTO> imageDTOs = new ArrayList<>();
		for (DashBoardCarouselImage image : images) {
			DashBoardCarouselImageDTO dto = new DashBoardCarouselImageDTO();
			dto.setCarouselId(image.getCarouselId().toHexString());
			dto.setCarouselPicture(Base64.getEncoder().encodeToString(image.getCarouselPicture()));
//			dto.setCarouselPictureName(image.getCarouselPictureName());
//			dto.setCarouselPictureType(image.getCarouselPictureType());
			imageDTOs.add(dto);
		}
		if (imageDTOs.isEmpty()) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No data found");
		}
		return imageDTOs;
	}

	@Override
	public Optional<DashBoardCarouselImageDTO> getImageById(String carouselId) {
		return imageRepository.findById(new ObjectId(carouselId)).map(image -> {
			DashBoardCarouselImageDTO dto = new DashBoardCarouselImageDTO();
			dto.setCarouselId(image.getCarouselId().toHexString());
			dto.setCarouselPicture(Base64.getEncoder().encodeToString(image.getCarouselPicture()));
//			dto.setCarouselPictureName(image.getCarouselPictureName());
//			dto.setCarouselPictureType(image.getCarouselPictureType());
			return dto;
		});
	}

	@Override
	public Optional<DashBoardCarouselImageDTO> updateImage(String carouselId, DashBoardCarouselImageDTO imageDTO) {
		return imageRepository.findById(new ObjectId(carouselId)).map(image -> {
			byte[] imageBytes = Base64.getDecoder().decode(imageDTO.getCarouselPicture());
			image.setCarouselPicture(imageBytes);
//			image.setCarouselPictureName(imageDTO.getCarouselPictureName());
//			image.setCarouselPictureType(imageDTO.getCarouselPictureType());
			DashBoardCarouselImage updatedImage = imageRepository.save(image);

			DashBoardCarouselImageDTO responseDTO = new DashBoardCarouselImageDTO();
			responseDTO.setCarouselId(updatedImage.getCarouselId().toHexString());
			responseDTO.setCarouselPicture(Base64.getEncoder().encodeToString(updatedImage.getCarouselPicture()));
//			responseDTO.setCarouselPictureName(updatedImage.getCarouselPictureName());
//			responseDTO.setCarouselPictureType(updatedImage.getCarouselPictureType());

			System.out.println("Data updated successfully");
			return responseDTO;
		});
	}

	@Override
	public String deleteImage(String carouselId) {
		if (imageRepository.existsById(new ObjectId(carouselId))) {
			imageRepository.deleteById(new ObjectId(carouselId));
			System.out.println("Delete successful");
			return "Delete successful";
		}
		return "Data not found";

	}

}