package com.exploreindia.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.exploreindia.entity.Destinations;
import com.exploreindia.entity.Package;
import com.exploreindia.repository.DestinationRepository;
import com.exploreindia.repository.PackageRepository;

@Service
public class PackageServiceImpl implements PackageService {

    @Autowired
    private PackageRepository packageRepo;

    @Autowired
    private DestinationRepository destinationRepo;

    @Override
    public Package createPackage(int destinationId, Package pkg) {
        Destinations destination = destinationRepo.findById(destinationId)
                .orElseThrow(() -> new RuntimeException("Destination not found with id: " + destinationId));
        pkg.setDestination(destination);
        return packageRepo.save(pkg);
    }

    @Override
    public Package updatePackage(int pid, Package updatedPackage) {
        Package existing = packageRepo.findById(pid)
                .orElseThrow(() -> new RuntimeException("Package not found with id: " + pid));

        existing.setType(updatedPackage.getType());
        existing.setDescription(updatedPackage.getDescription());
        existing.setPrice(updatedPackage.getPrice());
        existing.setDurationDays(updatedPackage.getDurationDays());

        return packageRepo.save(existing);
    }

    @Override
    public void deletePackage(int pid) {
        packageRepo.deleteById(pid);
    }

    @Override
    public List<Package> getPackagesByDestination(int destinationId) {
        Destinations destination = destinationRepo.findById(destinationId)
                .orElseThrow(() -> new RuntimeException("Destination not found with id: " + destinationId));
        return packageRepo.findByDestination(destination);
    }

    @Override
    public Package getPackageById(int pid) {
        return packageRepo.findById(pid)
                .orElseThrow(() -> new RuntimeException("Package not found with id: " + pid));
    }
    
    // Get all packages
    @Override
    public List<Package> getAllPackages() {
		return packageRepo.findAll();
	}
}
