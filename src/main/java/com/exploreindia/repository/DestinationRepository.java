package com.exploreindia.repository;

import java.util.List;
import java.util.Optional;

import javax.print.attribute.standard.Destination;

import org.springframework.data.jpa.repository.JpaRepository;

import com.exploreindia.entity.Destinations;
import com.exploreindia.entity.Package;

public interface DestinationRepository extends JpaRepository<Destinations, Integer>{
	List<Destinations> findByFeaturedTrue();

	Optional<Package> findByDid(int did);

	Destination save(Package dest);
}
