package com.suman.airline_management_system.service;

import com.suman.airline_management_system.model.Flight;
import com.suman.airline_management_system.repository.FlightRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service // Tells Spring this is the Business Logic tier
public class FlightService {

    // Dependency Injection: Bring in our database handler
    private final FlightRepository flightRepository;

    public FlightService(FlightRepository flightRepository) {
        this.flightRepository = flightRepository;
    }

    // Business Logic Method: Get all flights
    public List<Flight> getAllFlights() {
        return flightRepository.findAll();
    }

    // Business Logic Method: Add a new flight
    public Flight saveFlight(Flight flight) {
        // Here is where you would add rules in the future!
        // Example: if (flight.getFlightNumber() == null) throw error...
        return flightRepository.save(flight);
    }
}