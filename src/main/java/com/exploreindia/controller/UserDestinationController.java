//package com.exploreindia.controller;
//
//import java.util.List;
//import java.util.Optional;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import com.exploreindia.entity.Destinations;
//import com.exploreindia.service.DestinationService;
//
//@RestController
//@RequestMapping("/api/user/destinations")
//@CrossOrigin("*")
//public class UserDestinationController {
//
//    @Autowired
//    private DestinationService destinationService;
//
//    @GetMapping
//    public ResponseEntity<List<Destinations>> getAllDestinations() {
//        return ResponseEntity.ok(destinationService.getAllDestinations());
//    }
//
//    @GetMapping("/{did}")
//    public ResponseEntity<Optional<Destinations>> getDestinationById(@PathVariable int did) {
//        return ResponseEntity.ok(destinationService.getDestinationById(did));
//    }
//}
