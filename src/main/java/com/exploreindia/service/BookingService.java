package com.exploreindia.service;

import com.exploreindia.entity.Booking;
import com.exploreindia.entity.BookingStatus;
import com.exploreindia.entity.Package;
import com.exploreindia.entity.UserReg;
import com.exploreindia.repository.BookingRepository;
import com.exploreindia.repository.PackageRepository;
import com.exploreindia.repository.RegisterRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepo;

    @Autowired
    private RegisterRepo userRepo;

    @Autowired
    private PackageRepository packageRepo;

    public Booking bookPackage(int userId, int pid, int peopleCount) {
        UserReg user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Package travelPackage = packageRepo.findByPid(pid)
                .orElseThrow(() -> new RuntimeException("Package not found"));

        Booking booking = new Booking();
        booking.setUser(user);
        booking.setTravelPackage(travelPackage);
        booking.setBookingDate(LocalDate.now());
        booking.setNumberOfPeople(peopleCount);
        booking.setStatus(BookingStatus.CONFIRMED);


        return bookingRepo.save(booking);
    }

    public List<Booking> getBookingsByUser(int userId) {
        UserReg user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return bookingRepo.findByUser(user);
    }

    public Booking cancelBooking(Long bookingId) {
        Booking booking = bookingRepo.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        booking.setStatus(BookingStatus.CANCELLED);
        return bookingRepo.save(booking);
    }
    
    public List<Booking> getAllBookings() {
        return bookingRepo.findAll();
    }

    public Booking updateBookingStatus(Long bookingId, BookingStatus status) {
        Booking booking = bookingRepo.findById(bookingId)
            .orElseThrow(() -> new RuntimeException("Booking not found"));
        booking.setStatus(status);
        return bookingRepo.save(booking);
    }

}
