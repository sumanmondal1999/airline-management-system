package com.suman.airline_management_system.controller;

import com.suman.airline_management_system.model.Flight;
import com.suman.airline_management_system.service.FlightService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/flights") // Base URL endpoint for flight resources
public class FlightController {

    private final FlightService flightService;

    // Spring injects the Service tier right here
    public FlightController(FlightService flightService) {
        this.flightService = flightService;
    }

    // Listens for GET requests on http://localhost:8081/api/flights
    @GetMapping
    public List<Flight> getAllFlights() {
        return flightService.getAllFlights();
    }
}