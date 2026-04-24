package com.exploreindia.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.exploreindia.entity.Package;
import com.exploreindia.entity.Destinations;

public interface PackageRepository extends JpaRepository<Package, Integer> {
    List<Package> findByDestination(Destinations destination);

	Optional<Package> findByPid(int pid);
	List<Package> findByFeaturedTrue();
}
