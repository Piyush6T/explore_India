package com.exploreindia.controller;

import com.exploreindia.dto.DestinationDTO;
import com.exploreindia.entity.Destinations;
import com.exploreindia.entity.DestinationImage;
//import com.exploreindia.entity.Destinations;
import com.exploreindia.service.DestinationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/destinations")
@CrossOrigin(origins = "*")
public class DestinationController {

    @Autowired
    private DestinationService destinationService;

    // ✅ Existing Simple Create Destination (basic)
    @PostMapping
    public ResponseEntity<Destinations> createDestination(@RequestBody Destinations destination) {
        Destinations created = destinationService.createDestination(destination);
        return ResponseEntity.ok(created);
    }

    // ✅ New: Create Destination with Rich Content using DTO
    @PostMapping("/rich")
    public ResponseEntity<Destinations> createRichDestination(@RequestBody DestinationDTO dto) {
        Destinations destination = new Destinations();

        // Set basic fields
        destination.setDname(dto.getDname());
        destination.setDescription(dto.getDescription());
        destination.setLocation(dto.getLocation());
        destination.setPrice(dto.getPrice());
        destination.setRating(dto.getRating());
        destination.setFeatured(dto.getFeatured());
        destination.setMapLink(dto.getMapLink());
        destination.setVideoUrl(dto.getVideoLink()); // ✅


        // Convert image URLs to DestinationImage entities
        List<DestinationImage> imageList = dto.getImages().stream().map(url -> {
            DestinationImage image = new DestinationImage();
            image.setImageUrl(url);
            image.setDestination(destination); // Bi-directional mapping
            return image;
        }).collect(Collectors.toList());

        destination.setImages(imageList);

        // Save destination
        Destinations saved = destinationService.saveDestinations(destination);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // ✅ Update a destination (Admin only)
    @PutMapping("/{id}")
    public ResponseEntity<Destinations> updateDestination(
            @PathVariable int id,
            @RequestBody Destinations destination) {
        Destinations updated = destinationService.updateDestination(id, destination);
        return ResponseEntity.ok(updated);
    }

    // ✅ Get all destinations (User & Admin)
    @GetMapping
    public ResponseEntity<List<Destinations>> getAllDestinations() {
        return ResponseEntity.ok(destinationService.getAllDestinations());
    }

    // ✅ Get destination by ID (User & Admin)
    @GetMapping("/{id}")
    public ResponseEntity<Destinations> getDestinationById(@PathVariable int id) {
        return ResponseEntity.ok(destinationService.getDestinationById(id));
    }

    // ✅ Delete destination (Admin only)
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDestination(@PathVariable int id) {
        destinationService.deleteDestination(id);
        return ResponseEntity.ok("Destination deleted successfully.");
    }
}
