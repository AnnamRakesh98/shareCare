package com.sharecare.services;

import java.util.Optional;
import com.sharecare.dto.DonationCarouselDTO;

public interface DonationCarouselService {
    DonationCarouselDTO createDonation(DonationCarouselDTO donationDTO);
    Iterable<DonationCarouselDTO> getAllDonations();
    Optional<DonationCarouselDTO> getDonationById(String donationId);
    Optional<DonationCarouselDTO> updateDonation(String donationId, DonationCarouselDTO donationDTO);
    String deleteDonation(String donationId);
}
