package com.sharecare.controller;

import java.util.Collections;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sharecare.dto.BloodRequestDTO;
import com.sharecare.dto.UserDTO;
import com.sharecare.entity.Notification;
import com.sharecare.services.NotificationService;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

    private final NotificationService notificationService;
    

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    /**
     * API to send a notification to eligible donors.
     */
    @PostMapping("/send/{requesterMobileNumber}")
    public ResponseEntity<String> sendNotification(@PathVariable String requesterMobileNumber,
                                                   @RequestBody BloodRequestDTO dto,
                                                   @RequestBody List<String> donorIds) {
        notificationService.sendNotification(dto, requesterMobileNumber, donorIds);
        return ResponseEntity.ok("Notification sent successfully.");
    }

    /**
     * API to get all notifications for a specific donor.
     */
    @GetMapping("/donor/{donorId}")
    public ResponseEntity<List<Notification>> getNotificationsForDonor(@PathVariable String donorId) {
        List<Notification> notifications = notificationService.getNotificationsForDonor(donorId);
        return ResponseEntity.ok(notifications);
    }

    /**
     * API to get notifications for a requester by mobile number.
     */
    @GetMapping("/requester/{mobileNumber}")
    public ResponseEntity<List<Notification>> getNotificationsByMobileNumber(@PathVariable String mobileNumber) {
        List<Notification> notifications = notificationService.getNotificationByMobileNumber(mobileNumber);
        return ResponseEntity.ok(notifications);
    }

    /**
     * API to handle donor response (accept/reject).
     */
    @PostMapping("/response/{donorId}/{notificationId}/{action}")
    public ResponseEntity<String> handleDonorResponse(@PathVariable String donorId,
                                                      @PathVariable String notificationId,
                                                      @PathVariable String action) {
        String response = notificationService.handleDonorResponse(donorId, notificationId, action);
        return ResponseEntity.ok(response);
    }

    /**
     * API to notify the requester when a donor is found.
     */
    @PostMapping("/notify-requester")
    public ResponseEntity<String> sendNotificationToRequester(@RequestBody UserDTO userDTO) {
        notificationService.sendNotificationToRequester(userDTO);
        return ResponseEntity.ok("Notification sent to requester.");
    }
  
    @GetMapping("/accepted-notifications/{donorId}")
    public ResponseEntity<List<Notification>> getAcceptedNotifications(@PathVariable String donorId) {
        List<Notification> notifications = notificationService.getDonorAcceptedNotificationsForReceiver(donorId);
        return ResponseEntity.ok(notifications);
    }

}
