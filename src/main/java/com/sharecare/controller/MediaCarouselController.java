package com.sharecare.controller;

import static com.sharecare.utils.ShareCareUtils.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import com.sharecare.dto.MediaCarouselDTO;
import com.sharecare.services.MediaCarouselService;

import java.util.Optional;

@RestController
@RequestMapping(value=MEDIA_CAROUSEL)
public class MediaCarouselController {

    @Autowired
    private MediaCarouselService mediaService;

    @PostMapping(value=ADD_MEDIA_CAROUSEL)
    public ResponseEntity<MediaCarouselDTO> createMedia(@RequestBody MediaCarouselDTO mediaDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(mediaService.createMedia(mediaDTO));
    }

    @GetMapping(value=GET_ALL_MEDIA_CAROUSEL)
    public ResponseEntity<?> getAllMedia() {
        var media = mediaService.getAllMedia();
        return media.iterator().hasNext() ? ResponseEntity.ok(media) :
                ResponseEntity.status(HttpStatus.NOT_FOUND).body("No media found");
    }

    @GetMapping(value=GET_MEDIA_CAROUSEL_BY_ID)
    public ResponseEntity<?> getMediaById(@PathVariable String carouselId) {
        Optional<MediaCarouselDTO> mediaDTO = mediaService.getMediaById(carouselId);
        return mediaDTO.map(ResponseEntity::ok)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Media not found"));
    }

    @PutMapping(value=UPDATE_MEDIA_CAROUSEL_BY_ID)
    public ResponseEntity<String> updateMedia(@PathVariable String carouselId, @RequestBody MediaCarouselDTO mediaDTO) {
        return mediaService.updateMedia(carouselId, mediaDTO)
                .map(dto -> ResponseEntity.ok("Media Carousel updated successfully!"))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body("Media not found"));
    }

    @DeleteMapping(value=DELETE_MEDIA_CAROUSEL_BY_ID)
    public ResponseEntity<String> deleteMedia(@PathVariable String carouselId) {
        String result = mediaService.deleteMedia(carouselId);
        return result.equals("Delete successful") ? ResponseEntity.ok(result) :
                ResponseEntity.status(HttpStatus.NOT_FOUND).body(result);
    }
}