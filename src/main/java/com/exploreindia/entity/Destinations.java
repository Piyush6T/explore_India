package com.exploreindia.entity;

import jakarta.persistence.*;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
@Table(name = "destinations")
public class Destinations {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int did;

    @Column(name = "dname")
    private String dname;
    
    @Column(name = "image")
    private String image;

	@Column(name = "description")
    private String description;

    @Column(name = "location")
    private String location;

    @Column(name = "price")
    private Double price;

    @Column(name = "rating")
    private Double rating;

    @Column(name = "video_url")
    private String videoUrl;

    @Column(name = "map_link")
    private String mapLink;

    @Column(name = "featured")
    private Boolean featured;

    // One-to-Many relationships
//    @OneToMany(mappedBy = "destination", cascade = CascadeType.ALL, orphanRemoval = true)
//    private List<DestinationImage> images;
    
    @OneToMany(mappedBy = "destination", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<DestinationImage> images;

    @OneToMany(mappedBy = "destination", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<DestinationHighlight> highlights;

    // Getters and Setters

    public int getDid() {
        return did;
    }

    public void setDid(int did) {
        this.did = did;
    }

    public String getDname() {
        return dname;
    }

    public void setDname(String dname) {
        this.dname = dname;
    }
    
    public String getImage() {
		return image;
	}

	public void setImage(String image) {
		this.image = image;
	}

	public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    public String getVideoUrl() {
        return videoUrl;
    }

    public void setVideoUrl(String videoUrl) {
        this.videoUrl = videoUrl;
    }

    public String getMapLink() {
        return mapLink;
    }

    public void setMapLink(String mapLink) {
        this.mapLink = mapLink;
    }

    public Boolean isFeatured() {
        return featured;
    }

    public void setFeatured(Boolean featured) {
        this.featured = featured;
    }

    public List<DestinationImage> getImages() {
        return images;
    }

    public void setImages(List<DestinationImage> images) {
        this.images = images;
    }

    public List<DestinationHighlight> getHighlights() {
        return highlights;
    }

    public void setHighlights(List<DestinationHighlight> highlights) {
        this.highlights = highlights;
    }
    
    @Override
   	public String toString() {
   		return "Destinations [did=" + did + ", dname=" + dname + ", image=" + image + ", description=" + description
   				+ ", location=" + location + ", price=" + price + ", rating=" + rating + ", videoUrl=" + videoUrl
   				+ ", mapLink=" + mapLink + ", featured=" + featured + ", images=" + images + ", highlights="
   				+ highlights + "]";
   	}
}
