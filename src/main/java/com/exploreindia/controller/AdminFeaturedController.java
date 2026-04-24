package com.exploreindia.controller;

import java.util.List;

//import javax.print.attribute.standard.Destination;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.exploreindia.entity.Destinations;
import com.exploreindia.service.FeaturedService;

@RestController
@RequestMapping("/admin/featured")
@CrossOrigin
public class AdminFeaturedController {

    @Autowired
    private FeaturedService featuredService;

    @GetMapping("/destinations")
    public ResponseEntity<List<Destinations>> getFeaturedDestinations() {
        return ResponseEntity.ok(featuredService.getFeaturedDestinations());
    }

    @GetMapping("/packages")
    public ResponseEntity<List<com.exploreindia.entity.Package>> getFeaturedPackages() {
        return ResponseEntity.ok(featuredService.getFeaturedPackages());
    }

//    @PutMapping("/destinations/{did}")
//    public ResponseEntity<Destination> updateFeaturedDestination(@PathVariable int did, @RequestParam Boolean featured) {
//        return ResponseEntity.ok(featuredService.setDestinationFeatured(did, featured));
//    }

    @PutMapping("/packages/{pid}")
    public ResponseEntity<com.exploreindia.entity.Package> updateFeaturedPackage(@PathVariable int pid, @RequestParam Boolean featured) {
        return ResponseEntity.ok(featuredService.setPackageFeatured(pid, featured));
    }
}
