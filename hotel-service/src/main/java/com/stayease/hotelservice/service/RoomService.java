package com.stayease.hotelservice.service;

import com.stayease.hotelservice.model.Room;
import com.stayease.hotelservice.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoomService {

    private final RoomRepository roomRepository;

    public Room addRoom(Room room) {
        return roomRepository.save(room);
    }

    public List<Room> getRoomsByHotel(Long hotelId) {
        return roomRepository.findByHotelId(hotelId);
    }

    public List<Room> getAvailableRooms(Long hotelId) {
        return roomRepository.findByHotelIdAndAvailable(hotelId, true);
    }

    public Room updateRoom(Long id, Room room) {
        Room existing = roomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Room not found!"));
        existing.setHotelId(room.getHotelId());
        existing.setRoomNumber(room.getRoomNumber());
        existing.setRoomType(room.getRoomType());
        existing.setPricePerNight(room.getPricePerNight());
        existing.setMaxOccupancy(room.getMaxOccupancy());
        existing.setAvailable(room.isAvailable());
        existing.setAmenities(room.getAmenities());
        existing.setDescription(room.getDescription());
        return roomRepository.save(existing);
    }

    public void deleteRoom(Long id) {
        roomRepository.deleteById(id);
    }
}