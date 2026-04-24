package com.exploreindia.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.exploreindia.entity.Package;
import com.exploreindia.service.PackageService;

@RestController
@RequestMapping("/api/packages")
@CrossOrigin("*")
public class PackageController {

    @Autowired
    private PackageService packageService;

    @PostMapping("/destination/{destinationId}")
    public ResponseEntity<Package> createPackage(@PathVariable int destinationId, @RequestBody Package pkg) {
        return ResponseEntity.ok(packageService.createPackage(destinationId, pkg));
    }

    @PutMapping("/{pid}")
    public ResponseEntity<Package> updatePackage(@PathVariable int pid, @RequestBody Package pkg) {
        return ResponseEntity.ok(packageService.updatePackage(pid, pkg));
    }

    @DeleteMapping("/{pid}")
    public ResponseEntity<Void> deletePackage(@PathVariable int pid) {
        packageService.deletePackage(pid);
        return ResponseEntity.noContent().build();
    }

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
