package com.sharecare.controller;
import static com.sharecare.utils.ShareCareUtils.*;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.sharecare.dto.DashBoardCarouselImageDTO;
import com.sharecare.services.DashBoardCarouselImageService;

@RestController
@RequestMapping(value=DASHBOARD_IMAGES)
public class DashBoardCarouselImageController {

    @Autowired
    private DashBoardCarouselImageService imageService;

    @PostMapping(value=ADD_IMAGE)
    public ResponseEntity<String> createImage(@RequestBody DashBoardCarouselImageDTO imageDTO) {
        imageService.createImage(imageDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body("Data saved successfully");
    }

    @GetMapping(value=GET_ALL_IMAGES)
    public ResponseEntity<?> getAllImages() {
        Iterable<DashBoardCarouselImageDTO> images = imageService.getAllImages();
        return images.iterator().hasNext() ? 
            ResponseEntity.ok(images) : ResponseEntity.status(HttpStatus.NOT_FOUND).body("No data found");
    }

    @GetMapping(value=GET_IMAGE_BY_CAROUSEL_ID)
    public ResponseEntity<?> getImageById(@PathVariable String carouselId) {
        return imageService.getImageById(carouselId)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Data not found"));
    }

    @PutMapping(value=UPDATE_BY_ID_CAROUSELID)
    public ResponseEntity<String> updateImage(@PathVariable String carouselId, @RequestBody DashBoardCarouselImageDTO imageDTO) {
        return imageService.updateImage(carouselId, imageDTO)
                .map(dto -> ResponseEntity.ok("Data updated successfully"))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Data not found"));
    }

    @DeleteMapping(value=DELETE_BY_ID_CAROUSELID)
    public ResponseEntity<String> deleteImage(@PathVariable String carouselId) {
        String result = imageService.deleteImage(carouselId);
        return result.equals("Delete successful") ?   ResponseEntity.ok(result) : ResponseEntity.status(HttpStatus.NOT_FOUND).body(result);
}
}