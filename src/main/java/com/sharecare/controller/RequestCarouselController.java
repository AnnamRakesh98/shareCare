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

import com.sharecare.dto.RequestCarouselDTO;
import com.sharecare.services.RequestCarsouelService;



@RestController
@RequestMapping(REQUEST_CAROUSEL)
public class RequestCarouselController {

    @Autowired
    private RequestCarsouelService requestService;

    @PostMapping(ADD_REQUEST_CAROUSEL)
    public ResponseEntity<String> createRequest(@RequestBody RequestCarouselDTO requestDTO) {
        requestService.createRequest(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body("Request Carousel Image added successfully!");
    }

    @GetMapping(GET_ALL_REQUEST_CAROUSEL)
    public ResponseEntity<?> getAllRequests() {
        var requests = requestService.getAllRequests();
        return requests.iterator().hasNext() ? ResponseEntity.ok(requests) : 
            ResponseEntity.status(HttpStatus.NOT_FOUND).body("No images found");
    }

    @GetMapping(GET_REQUEST_CAROUSEL_BY_ID)
    public ResponseEntity<?> getRequestById(@PathVariable String carouselId) {
        return requestService.getRequestById(carouselId)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Image not found"));
    }

    @PutMapping(UPDATE_REQUEST_CAROUSEL_BY_ID)
    public ResponseEntity<String> updateRequest(@PathVariable String carouselId, @RequestBody RequestCarouselDTO requestDTO) {
        return requestService.updateRequest(carouselId, requestDTO)
                .map(dto -> ResponseEntity.ok("Request Carousel Image updated successfully!"))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body("Request not found"));
    }

    @DeleteMapping(DELETE_REQUEST_CAROUSEL_BY_ID)
    public ResponseEntity<String> deleteRequest(@PathVariable String carouselId) {
        String result = requestService.deleteRequest(carouselId);
        return result.equals("Delete successful") ? ResponseEntity.ok(result) : 
            ResponseEntity.status(HttpStatus.NOT_FOUND).body(result);
    }
}
