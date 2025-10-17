package com.sharecare.services;

import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Optional;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sharecare.dto.DonationCarouselDTO;
import com.sharecare.entity.DonationCarousel;
import com.sharecare.repository.DonationCarouselRepository;

@Service
public class DonationCarouselServiceImpl implements DonationCarouselService {

    @Autowired
    private DonationCarouselRepository donationCarouselRepository;

    @Override
    public DonationCarouselDTO createDonation(DonationCarouselDTO donationDTO) {
        DonationCarousel donationCarousel = new DonationCarousel();
        donationCarousel.setCarouselPicture(Base64.getDecoder().decode(donationDTO.getCarouselPicture()));
        donationCarouselRepository.save(donationCarousel);

        DonationCarouselDTO responseDTO = new DonationCarouselDTO();
        responseDTO.setCarouselId(donationCarousel.getCarouselId().toHexString());
        responseDTO.setCarouselPicture(Base64.getEncoder().encodeToString(donationCarousel.getCarouselPicture()));

        return responseDTO;
    }

    @Override
    public Iterable<DonationCarouselDTO> getAllDonations() {
        List<DonationCarouselDTO> donationDTOs = new ArrayList<>();
        for (DonationCarousel donationCarousel : donationCarouselRepository.findAll()) {
            DonationCarouselDTO dto = new DonationCarouselDTO();
            dto.setCarouselId(donationCarousel.getCarouselId().toHexString());
            dto.setCarouselPicture(Base64.getEncoder().encodeToString(donationCarousel.getCarouselPicture()));
            donationDTOs.add(dto);
        }
        return donationDTOs;
    }

    @Override
    public Optional<DonationCarouselDTO> getDonationById(String donationId) {
        return donationCarouselRepository.findById(new ObjectId(donationId)).map(donationCarousel -> {
            DonationCarouselDTO dto = new DonationCarouselDTO();
            dto.setCarouselId(donationCarousel.getCarouselId().toHexString());
            dto.setCarouselPicture(Base64.getEncoder().encodeToString(donationCarousel.getCarouselPicture()));
            return dto;
        });
    }

    @Override
    public Optional<DonationCarouselDTO> updateDonation(String donationId, DonationCarouselDTO donationDTO) {
        return donationCarouselRepository.findById(new ObjectId(donationId)).map(donationCarousel -> {
            donationCarousel.setCarouselPicture(Base64.getDecoder().decode(donationDTO.getCarouselPicture()));
            DonationCarousel updatedDonationCarousel = donationCarouselRepository.save(donationCarousel);

            DonationCarouselDTO responseDTO = new DonationCarouselDTO();
            responseDTO.setCarouselId(updatedDonationCarousel.getCarouselId().toHexString());
            responseDTO.setCarouselPicture(Base64.getEncoder().encodeToString(updatedDonationCarousel.getCarouselPicture()));
            return responseDTO;
        });
    }

    @Override
    public String deleteDonation(String donationId) {
        if (donationCarouselRepository.existsById(new ObjectId(donationId))) {
            donationCarouselRepository.deleteById(new ObjectId(donationId));
            return "Delete successful";
        }
        return "Data not found";
    }
}
