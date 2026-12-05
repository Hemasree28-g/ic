package com.example.hotal.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.hotal.Service.BookingService;
import com.example.hotal.model.BookingEntity;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService service;

    public BookingController(BookingService service) {
        this.service = service;
    }

    // Create Booking
    @PostMapping
    public BookingEntity addBooking(@RequestBody BookingEntity booking) {
        return service.addBooking(booking);
    }

    // Get All Bookings
    @GetMapping
    public List<BookingEntity> getAllBookings() {
        return service.getAllBookings();
    }

    // Search By Customer
    @GetMapping("/customer/{name}")
    public List<BookingEntity> getBookingsByCustomer(
            @PathVariable String name) {
        return service.getBookingsByCustomer(name);
    }

    // Search By Room Number
    @GetMapping("/room/{roomNumber}")
    public List<BookingEntity> getBookingsByRoom(
            @PathVariable String roomNumber) {
        return service.getBookingsByRoom(roomNumber);
    }

    // Get Booking By ID
    @GetMapping("/{id}")
    public ResponseEntity<BookingEntity> getBookingById(
            @PathVariable int id) {

        BookingEntity booking = service.getBookingById(id);

        if (booking == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(booking);
    }

    // Update Booking
    @PutMapping("/{id}")
    public ResponseEntity<BookingEntity> updateBooking(
            @PathVariable int id,
            @RequestBody BookingEntity booking) {

        BookingEntity updated = service.updateBooking(id, booking);

        if (updated == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updated);
    }

    // Delete Booking
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBooking(@PathVariable int id) {

        boolean deleted = service.deleteBooking(id);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("Booking deleted successfully");
    }
}