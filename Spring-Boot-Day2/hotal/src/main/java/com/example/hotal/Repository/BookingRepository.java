package com.example.hotal.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.hotal.model.BookingEntity;

@Repository
public interface BookingRepository extends JpaRepository<BookingEntity, Integer> {

    // Search bookings by customer name
    List<BookingEntity> findByCustomerName(String customerName);

    // Search bookings by room number
    List<BookingEntity> findByRoomNumber(String roomNumber);

}
