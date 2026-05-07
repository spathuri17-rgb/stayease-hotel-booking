package com.stayease.notificationservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmailRequest {
    private String to;
    private String subject;
    private String body;
    private String guestName;
    private String hotelName;
    private String checkInDate;
    private String checkOutDate;
    private double totalPrice;
}