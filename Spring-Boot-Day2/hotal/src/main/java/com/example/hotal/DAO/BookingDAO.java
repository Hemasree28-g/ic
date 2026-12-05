package com.example.hotal.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.hotal.Repository.BookingRepository;
import com.example.hotal.model.BookingEntity;

@Component
public class BookingDAO {

    private final BookingRepository repository;

    public BookingDAO(BookingRepository repository) {
        this.repository = repository;
    }

    // Create Booking
    public BookingEntity saveBooking(BookingEntity booking) {
        return repository.save(booking);
    }

    // Get All Bookings
    public List<BookingEntity> getAllBookings() {
        return repository.findAll();
    }

    // Get Booking By ID
    public BookingEntity getBookingById(int id) {
        return repository.findById(id).orElse(null);
    }

    // Update Booking
    public BookingEntity updateBooking(BookingEntity booking) {
        return repository.save(booking);
    }

    // Delete Booking
    public void deleteBooking(int id) {
        repository.deleteById(id);
    }

    // Search By Customer
    public List<BookingEntity> getBookingsByCustomer(String customerName) {
        return repository.findByCustomerName(customerName);
    }

    // Search By Room Number
    public List<BookingEntity> getBookingsByRoom(String roomNumber) {
        return repository.findByRoomNumber(roomNumber);
    }
}