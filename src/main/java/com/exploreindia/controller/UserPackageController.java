package com.exploreindia.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.exploreindia.entity.Package;
import com.exploreindia.service.PackageService;

@RestController
@RequestMapping("/api/user/packages")
@CrossOrigin("*")
public class UserPackageController {

    @Autowired
    private PackageService packageService;

    // Get packages for a specific destination
    @GetMapping("/destination/{destinationId}")
    public ResponseEntity<List<Package>> getPackagesByDestination(@PathVariable int destinationId) {
        return ResponseEntity.ok(packageService.getPackagesByDestination(destinationId));
    }

    @GetMapping("/{pid}")
    public ResponseEntity<Package> getPackageById(@PathVariable int pid) {
        return ResponseEntity.ok(packageService.getPackageById(pid));
    }
    
    // Get all Packages
    @GetMapping("/all")
    public ResponseEntity<List<Package>> getAllPackages() {
		return ResponseEntity.ok(packageService.getAllPackages());
	}
    
    
}
