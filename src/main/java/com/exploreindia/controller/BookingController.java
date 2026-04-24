package com.exploreindia.controller;

import com.exploreindia.entity.Booking;
import com.exploreindia.service.BookingService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user/bookings")
@CrossOrigin(origins = "*")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping("/book")
    public ResponseEntity<Booking> bookPackage(
            @RequestParam int uid,
            @RequestParam int pid,
            @RequestParam int numberOfPeople) {
        return ResponseEntity.ok(bookingService.bookPackage(uid, pid, numberOfPeople));
    }

    @GetMapping("/{uid}")
    public ResponseEntity<List<Booking>> getUserBookings(@PathVariable int uid) {
        return ResponseEntity.ok(bookingService.getBookingsByUser(uid));
    }

    @PutMapping("/cancel/{bookingId}")
    public ResponseEntity<Booking> cancelBooking(@PathVariable Long bookingId) {
        return ResponseEntity.ok(bookingService.cancelBooking(bookingId));
    }
}
