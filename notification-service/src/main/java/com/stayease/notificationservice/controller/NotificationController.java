package com.stayease.notificationservice.controller;

import com.stayease.notificationservice.dto.EmailRequest;
import com.stayease.notificationservice.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class NotificationController {

    private final EmailService emailService;

    @PostMapping("/booking-confirmation")
    public ResponseEntity<String> sendBookingConfirmation(@RequestBody EmailRequest request) {
        emailService.sendBookingConfirmation(request);
        return ResponseEntity.ok("Booking confirmation email sent successfully!");
    }

    @PostMapping("/booking-cancellation")
    public ResponseEntity<String> sendBookingCancellation(@RequestBody EmailRequest request) {
        emailService.sendBookingCancellation(request);
        return ResponseEntity.ok("Booking cancellation email sent successfully!");
    }
}