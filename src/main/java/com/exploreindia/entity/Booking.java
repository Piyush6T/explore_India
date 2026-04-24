package com.exploreindia.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private UserReg user;

    @ManyToOne
    private Package travelPackage;

    private LocalDate bookingDate;
    private int numberOfPeople;
    
    @Enumerated(EnumType.STRING)
    private BookingStatus status = BookingStatus.PENDING; // e.g., "CONFIRMED", "CANCELLED"
    
    
 // Getters & Setters
    
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public UserReg getUser() {
		return user;
	}
	public void setUser(UserReg user) {
		this.user = user;
	}
	public Package getTravelPackage() {
		return travelPackage;
	}
	public void setTravelPackage(Package travelPackage) {
		this.travelPackage = travelPackage;
	}
	public LocalDate getBookingDate() {
		return bookingDate;
	}
	public void setBookingDate(LocalDate bookingDate) {
		this.bookingDate = bookingDate;
	}
	public int getNumberOfPeople() {
		return numberOfPeople;
	}
	public void setNumberOfPeople(int numberOfPeople) {
		this.numberOfPeople = numberOfPeople;
	}
	public BookingStatus getStatus() {
		return status;
	}
	public void setStatus(BookingStatus status) {
		this.status = status;
	}
	
	
	@Override
	public String toString() {
		return "Booking [id=" + id + ", user=" + user + ", travelPackage=" + travelPackage + ", bookingDate="
				+ bookingDate + ", numberOfPeople=" + numberOfPeople + ", status=" + status + "]";
	}

    
    
    
}
