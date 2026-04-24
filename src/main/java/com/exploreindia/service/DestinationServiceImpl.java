package com.exploreindia.service;

import com.exploreindia.entity.Destinations;
//import com.exploreindia.entity.DestinationImage;
//import com.exploreindia.entity.DestinationHighlight;
import com.exploreindia.repository.DestinationRepository;
//import com.exploreindia.service.DestinationService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DestinationServiceImpl implements DestinationService {

    @Autowired
    private DestinationRepository destinationRepository;

    @Override
    @Transactional
    public Destinations createDestination(Destinations destination) {
        if (destination.getImages() != null) {
            destination.getImages().forEach(img -> img.setDestination(destination));
        }
        if (destination.getHighlights() != null) {
            destination.getHighlights().forEach(hl -> hl.setDestination(destination));
        }
        return destinationRepository.save(destination);
    }

    @Override
    @Transactional
    public Destinations updateDestination(int id, Destinations updated) {
        Optional<Destinations> existingOpt = destinationRepository.findById(id);
        if (existingOpt.isEmpty()) {
            throw new RuntimeException("Destination not found");
        }

        Destinations existing = existingOpt.get();
        existing.setDname(updated.getDname());
        existing.setDescription(updated.getDescription());
        existing.setLocation(updated.getLocation());
        existing.setPrice(updated.getPrice());
        existing.setRating(updated.getRating());
        existing.setVideoUrl(updated.getVideoUrl());
        existing.setMapLink(updated.getMapLink());
        existing.setFeatured(updated.isFeatured());

        // Clear and set new images
        existing.getImages().clear();
        if (updated.getImages() != null) {
            updated.getImages().forEach(img -> {
                img.setDestination(existing);
                existing.getImages().add(img);
            });
        }

        // Clear and set new highlights
        existing.getHighlights().clear();
        if (updated.getHighlights() != null) {
            updated.getHighlights().forEach(hl -> {
                hl.setDestination(existing);
                existing.getHighlights().add(hl);
            });
        }

        return destinationRepository.save(existing);
    }

    @Override
    public List<Destinations> getAllDestinations() {
        return destinationRepository.findAll();
    }

    @Override
    public Destinations getDestinationById(int id) {
        return destinationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Destination not found"));
    }

    @Override
    public void deleteDestination(int id) {
        destinationRepository.deleteById(id);
    }

    @Override
    @Transactional
    public Destinations saveDestinations(Destinations destination) {
        if (destination.getImages() != null) {
            destination.getImages().forEach(img -> img.setDestination(destination));
        }
        if (destination.getHighlights() != null) {
            destination.getHighlights().forEach(hl -> hl.setDestination(destination));
        }
        return destinationRepository.save(destination); // ✅
    }

}
