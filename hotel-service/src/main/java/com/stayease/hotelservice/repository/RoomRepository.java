package com.stayease.hotelservice.repository;

import com.stayease.hotelservice.model.Room;
import com.stayease.hotelservice.model.RoomType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {
    List<Room> findByHotelId(Long hotelId);
    List<Room> findByHotelIdAndAvailable(Long hotelId, boolean available);
    List<Room> findByHotelIdAndRoomType(Long hotelId, RoomType roomType);
}