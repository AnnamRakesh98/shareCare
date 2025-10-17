package com.sharecare.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import static com.sharecare.utils.ShareCareUtils.*;
import org.springframework.web.server.ResponseStatusException;

import com.sharecare.dto.ReceiverCarouselDTO;
import com.sharecare.services.ReceiverCarouselService;

@RestController
@RequestMapping(value =RECEIVER_CAROUSEL)
public class ReceiverCarouselController {

    @Autowired
    private ReceiverCarouselService carouselService;

    @PostMapping(value = ADD_RECEIVER_CAROUSEL)
    public ResponseEntity<String> createImage(@RequestBody ReceiverCarouselDTO imageDTO) {
        carouselService.createImage(imageDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body("Receiver Carousel Image added successfully!");
    }

    @GetMapping(value = GET_ALL_RECEIVER_CAROUSEL)
    public ResponseEntity<?> getAllImages() {
        var images = carouselService.getAllImages();
        return images.iterator().hasNext() ? ResponseEntity.ok(images) : 
            ResponseEntity.status(HttpStatus.NOT_FOUND).body("No images found");
    }

    @GetMapping(value = GET_RECEIVER_CAROUSEL_BY_ID)
    public ResponseEntity<?> getImageById(@PathVariable String carouselId) {
        return carouselService.getImageById(carouselId)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Image not found"));
    }

    @PutMapping(value = UPDATE_RECEIVER_CAROUSEL_BY_ID)
    public ResponseEntity<String> updateImage(@PathVariable String carouselId, @RequestBody ReceiverCarouselDTO imageDTO) {
        return carouselService.updateImage(carouselId, imageDTO)
                .map(dto -> ResponseEntity.ok("Receiver Carousel Image updated successfully!"))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Image not found"));
    }

    @DeleteMapping(value = DELETE_RECEIVER_CAROUSEL_BY_ID)
    public ResponseEntity<String> deleteImage(@PathVariable String carouselId) {
        String result = carouselService.deleteImage(carouselId);
        return result.equals("Delete successful") ? ResponseEntity.ok(result) : 
            ResponseEntity.status(HttpStatus.NOT_FOUND).body(result);
    }
}
