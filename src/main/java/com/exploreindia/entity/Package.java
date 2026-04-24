package com.exploreindia.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "packages")
public class Package {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int pid;

    private String type;  // Standard, Couple, Group, Family
    private String description;
    private double price;
    private int durationDays; // e.g., 3 days, 5 days
    private Boolean featured;

    @ManyToOne
    @JoinColumn(name = "destination_id")
    private Destinations destination;

    public Package() {}

    // Getters and Setters

    public int getPid() {
        return pid;
    }

    public void setPid(int pid) {
        this.pid = pid;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getDurationDays() {
        return durationDays;
    }

    public void setDurationDays(int durationDays) {
        this.durationDays = durationDays;
    }

    public Destinations getDestination() {
        return destination;
    }

    public void setDestination(Destinations destination) {
        this.destination = destination;
    }

	@Override
	public String toString() {
		return "Package [pid=" + pid + ", type=" + type + ", description=" + description + ", price=" + price
				+ ", durationDays=" + durationDays + ", destination=" + destination + "]";
	}

	public Boolean isFeatured() {
		return featured;
	}

	public void setFeatured(Boolean featured) {
		this.featured = featured;
	}
    
    
}
