package com.exploreindia.service;

import com.exploreindia.entity.Destinations;

import java.util.List;

public interface DestinationService {

    Destinations createDestination(Destinations destination);

    Destinations updateDestination(int id, Destinations destination);

    List<Destinations> getAllDestinations();

    Destinations getDestinationById(int id);

    void deleteDestination(int id);

	Destinations saveDestinations(Destinations destination);
}
