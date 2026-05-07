package com.stayease.hotelservice.service;

import com.stayease.hotelservice.model.Hotel;
import com.stayease.hotelservice.repository.HotelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HotelService {

    private final HotelRepository hotelRepository;

    public Hotel addHotel(Hotel hotel) {
        return hotelRepository.save(hotel);
    }

    public List<Hotel> getAllHotels() {
        return hotelRepository.findAll();
    }

    public Hotel getHotelById(Long id) {
        return hotelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hotel not found!"));
    }

    public Hotel updateHotel(Long id, Hotel hotel) {
        Hotel existing = getHotelById(id);
        existing.setName(hotel.getName());
        existing.setLocation(hotel.getLocation());
        existing.setDescription(hotel.getDescription());
        existing.setRating(hotel.getRating());
        existing.setAmenities(hotel.getAmenities());
        existing.setImageUrl(hotel.getImageUrl());
        return hotelRepository.save(existing);
    }

    public void deleteHotel(Long id) {
        hotelRepository.deleteById(id);
    }

    public List<Hotel> searchByLocation(String location) {
        return hotelRepository.findByLocationContainingIgnoreCase(location);
    }
}