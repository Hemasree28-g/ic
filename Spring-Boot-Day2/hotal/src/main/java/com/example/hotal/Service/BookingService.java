package com.example.hotal.Service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.hotal.DAO.BookingDAO;
import com.example.hotal.model.BookingEntity;

@Service
public class BookingService {

    private final BookingDAO dao;

    public BookingService(BookingDAO dao) {
        this.dao = dao;
    }
    // Validate Booking
    private void validateBooking(BookingEntity booking) {

        if (booking.getCustomerName() == null ||
                booking.getCustomerName().isBlank()) {
            throw new IllegalArgumentException("Customer name is required");
        }

        if (booking.getPhoneNumber() == null ||
                booking.getPhoneNumber().isBlank()) {
            throw new IllegalArgumentException("Phone number is required");
        }

        if (booking.getRoomNumber() == null ||
                booking.getRoomNumber().isBlank()) {
            throw new IllegalArgumentException("Room number is required");
        }

        if (booking.getCheckInDate() == null ||
                booking.getCheckOutDate() == null) {
            throw new IllegalArgumentException("Booking dates are required");
        }

        if (!booking.getCheckOutDate().isAfter(booking.getCheckInDate())) {
            throw new IllegalArgumentException(
                "Check-out date must be after check-in date"
            );
        }
    }

    // Check Room Availability
    private void checkRoomAvailability(BookingEntity booking) {

        List<BookingEntity> existingBookings =
                dao.getBookingsByRoom(booking.getRoomNumber());

        for (BookingEntity existing : existingBookings) {

            if (existing.getId() == booking.getId()) {
                continue;
            }

            boolean overlapping =
                    booking.getCheckInDate().isBefore(existing.getCheckOutDate())
                    &&
                    booking.getCheckOutDate().isAfter(existing.getCheckInDate());

            if (overlapping) {
                throw new IllegalArgumentException(
                    "Room is already booked for the selected dates"
                );
            }
        }
    }

    // Create Booking
    public BookingEntity addBooking(BookingEntity booking) {

        validateBooking(booking);
        checkRoomAvailability(booking);

        return dao.saveBooking(booking);
    }

    // Get All Bookings
    public List<BookingEntity> getAllBookings() {
        return dao.getAllBookings();
    }

    // Get Booking By ID
    public BookingEntity getBookingById(int id) {
        return dao.getBookingById(id);
    }

    // Update Booking
    public BookingEntity updateBooking(int id, BookingEntity booking) {

        BookingEntity existing = dao.getBookingById(id);

        if (existing == null) {
            return null;
        }

        validateBooking(booking);

        booking.setId(id);
        checkRoomAvailability(booking);

        existing.setCustomerName(booking.getCustomerName());
        existing.setPhoneNumber(booking.getPhoneNumber());
        existing.setRoomNumber(booking.getRoomNumber());
        existing.setCheckInDate(booking.getCheckInDate());
        existing.setCheckOutDate(booking.getCheckOutDate());

        return dao.updateBooking(existing);
    }

    // Delete Booking
    public boolean deleteBooking(int id) {

        BookingEntity booking = dao.getBookingById(id);

        if (booking == null) {
            return false;
        }

        dao.deleteBooking(id);
        return true;
    }

    // Search By Customer
    public List<BookingEntity> getBookingsByCustomer(String name) {
        return dao.getBookingsByCustomer(name);
    }

    // Search By Room
    public List<BookingEntity> getBookingsByRoom(String roomNumber) {
        return dao.getBookingsByRoom(roomNumber);
    }
}