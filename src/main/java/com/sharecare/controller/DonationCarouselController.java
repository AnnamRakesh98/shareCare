package com.sharecare.controller;

import static com.sharecare.utils.ShareCareUtils.ADD_DONATION_CAROUSEL;
import static com.sharecare.utils.ShareCareUtils.DELETE_DONATION_CAROUSEL_BY_ID;
import static com.sharecare.utils.ShareCareUtils.DONATION_CAROUSEL;
import static com.sharecare.utils.ShareCareUtils.GET_ALL_DONATION_CAROUSEL;
import static com.sharecare.utils.ShareCareUtils.GET_DONATION_CAROUSEL_BY_ID;
import static com.sharecare.utils.ShareCareUtils.UPDATE_DONATION_CAROUSEL_BY_ID;

import java.util.Optional;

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

import com.sharecare.dto.DonationCarouselDTO;
import com.sharecare.services.DonationCarouselService;

@RestController
@RequestMapping(DONATION_CAROUSEL)
public class DonationCarouselController {

    @Autowired
    private DonationCarouselService donationCarouselService;

    // Endpoint to create a new donation carousel image
    @PostMapping(ADD_DONATION_CAROUSEL)
    public ResponseEntity<String> createDonation(@RequestBody DonationCarouselDTO donationDTO) {
        donationCarouselService.createDonation(donationDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body("Donation Carousel Image added successfully!");
    }

    // Endpoint to get all donation carousel images
    @GetMapping(GET_ALL_DONATION_CAROUSEL)
    public ResponseEntity<?> getAllDonations() {
        var donations = donationCarouselService.getAllDonations();
        return donations.iterator().hasNext() ? ResponseEntity.ok(donations) : 
            ResponseEntity.status(HttpStatus.NOT_FOUND).body("No images found");
    }

    // Endpoint to get a specific donation carousel image by ID
    @GetMapping(GET_DONATION_CAROUSEL_BY_ID)
    public ResponseEntity<?> getDonationById(@PathVariable String carouselId) {
        Optional<DonationCarouselDTO> donationDTO = donationCarouselService.getDonationById(carouselId);
        if (donationDTO.isPresent()) {
            return ResponseEntity.ok(donationDTO.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Donation not found");
        }
    }

    // Endpoint to update an existing donation carousel image
    @PutMapping(UPDATE_DONATION_CAROUSEL_BY_ID)
    public ResponseEntity<String> updateDonation(@PathVariable String carouselId, @RequestBody DonationCarouselDTO donationDTO) {
        Optional<DonationCarouselDTO> updatedDonation = donationCarouselService.updateDonation(carouselId, donationDTO);
        if (updatedDonation.isPresent()) {
            return ResponseEntity.ok("Donation Carousel Image updated successfully!");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Donation not found");
        }
    }

    // Endpoint to delete a donation carousel image by ID
    @DeleteMapping(DELETE_DONATION_CAROUSEL_BY_ID)
    public ResponseEntity<String> deleteDonation(@PathVariable String carouselId) {
        String result = donationCarouselService.deleteDonation(carouselId);
        if (result.equals("Delete successful")) {
            return ResponseEntity.ok(result);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(result);
        }
    }
}
