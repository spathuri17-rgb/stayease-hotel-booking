package com.stayease.notificationservice.service;

import com.stayease.notificationservice.dto.EmailRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    @Value("${app.mail.sender}")
    private String senderEmail;

    public void sendBookingConfirmation(EmailRequest request) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(senderEmail);
        message.setTo(request.getTo());
        message.setSubject("Booking Confirmation - StayEase");
        message.setText(buildEmailBody(request));
        mailSender.send(message);
    }

    public void sendBookingCancellation(EmailRequest request) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(senderEmail);
        message.setTo(request.getTo());
        message.setSubject("Booking Cancellation - StayEase");
        message.setText(buildCancellationBody(request));
        mailSender.send(message);
    }

    private String buildEmailBody(EmailRequest request) {
        return "Dear " + request.getGuestName() + ",\n\n" +
                "Your booking has been confirmed!\n\n" +
                "Booking Details:\n" +
                "Hotel: " + request.getHotelName() + "\n" +
                "Check-in: " + request.getCheckInDate() + "\n" +
                "Check-out: " + request.getCheckOutDate() + "\n" +
                "Total Price: $" + request.getTotalPrice() + "\n\n" +
                "Thank you for choosing StayEase!\n\n" +
                "Best regards,\n" +
                "StayEase Team";
    }

    private String buildCancellationBody(EmailRequest request) {
        return "Dear " + request.getGuestName() + ",\n\n" +
                "Your booking has been cancelled.\n\n" +
                "Cancelled Booking Details:\n" +
                "Hotel: " + request.getHotelName() + "\n" +
                "Check-in: " + request.getCheckInDate() + "\n" +
                "Check-out: " + request.getCheckOutDate() + "\n\n" +
                "We hope to see you again soon!\n\n" +
                "Best regards,\n" +
                "StayEase Team";
    }
}