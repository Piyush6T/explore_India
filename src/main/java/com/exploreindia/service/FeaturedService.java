package com.exploreindia.service;

import java.util.List;

//import javax.print.attribute.standard.Destination;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.exploreindia.entity.Destinations;
import com.exploreindia.entity.Package;
import com.exploreindia.repository.DestinationRepository;
import com.exploreindia.repository.PackageRepository;

@Service
public class FeaturedService {

    @Autowired
    private DestinationRepository destinationRepository;

    @Autowired
    private PackageRepository packageRepository;

    public List<Destinations> getFeaturedDestinations() {
        return destinationRepository.findByFeaturedTrue();
    }

    public List<Package> getFeaturedPackages() {
        return packageRepository.findByFeaturedTrue();
    }

//    public Destination setDestinationFeatured(int did, Boolean featured) {
//        Package dest = destinationRepository.findByDid(did)
//                .orElseThrow(() -> new RuntimeException("Destination not found"));
//        dest.setFeatured(featured);
//        return destinationRepository.save(dest);
//    }

    public Package setPackageFeatured(int pid, Boolean featured) {
        Package pkg = packageRepository.findByPid(pid)
                .orElseThrow(() -> new RuntimeException("Package not found"));
        pkg.setFeatured(featured);
        return packageRepository.save(pkg);
    }
}
