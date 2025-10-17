package com.sharecare.services;

import java.time.LocalDate;
import java.util.List;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.sharecare.entity.User;
import com.sharecare.repository.UserRepository;

@Service
public class DonationStatusResetService {

    private final UserRepository userRepository;

    public DonationStatusResetService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Scheduled(cron = "0 0 0 * * ?") // Runs daily at midnight
    public void resetDonationStatus() {
        List<User> donors = userRepository.findByBloodDonationStatus(true); // Find donors who donated
        LocalDate today = LocalDate.now();

        donors.forEach(donor -> {
            if (donor.getBloodDonatedDate() != null) {
                LocalDate lastDonationDate = LocalDate.parse(donor.getBloodDonatedDate());
                if (lastDonationDate.plusMonths(3).isBefore(today)) {
                    donor.setBloodDonationStatus(false); // Reset status after 3 months
                    donor.setBloodDonatedDate(null);
                    userRepository.save(donor);
                }
            }
        });
    }
}
