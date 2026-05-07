package com.stayease.hotelservice.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "rooms")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long hotelId;

    private String roomNumber;

    @Enumerated(EnumType.STRING)
    private RoomType roomType;

    private double pricePerNight;

    private int maxOccupancy;

    private boolean available;

    private String amenities;

    private String description;

    public enum RoomType {
        SINGLE, DOUBLE, SUITE, DELUXE
    }
}