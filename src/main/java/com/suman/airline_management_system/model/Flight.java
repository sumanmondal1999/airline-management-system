package com.suman.airline_management_system.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "FLIGHTS") // Explicitly names the table in your H2 database
public class Flight {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Automatically auto-increments the ID (1, 2, 3...)
    private Long id;

    private String flightNumber;
    private String airline;
    private String departureCity;
    private String arrivalCity;
    private String departureTime;

    // ===================================================================
    // CONSTRUCTORS
    // ===================================================================
    public Flight() {
    }

    public Flight(String flightNumber, String airline, String departureCity, String arrivalCity, String departureTime) {
        this.flightNumber = flightNumber;
        this.airline = airline;
        this.departureCity = departureCity;
        this.arrivalCity = arrivalCity;
        this.departureTime = departureTime;
    }

    // ===================================================================
    // GETTERS AND SETTERS
    // ===================================================================
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFlightNumber() { return flightNumber; }
    public void setFlightNumber(String flightNumber) { this.flightNumber = flightNumber; }

    public String getAirline() { return airline; }
    public void setAirline(String airline) { this.airline = airline; }

    public String getDepartureCity() { return departureCity; }
    public void setDepartureCity(String departureCity) { this.departureCity = departureCity; }

    public String getArrivalCity() { return arrivalCity; }
    public void setArrivalCity(String arrivalCity) { this.arrivalCity = arrivalCity; }

    public String getDepartureTime() { return departureTime; }
    public void setDepartureTime(String departureTime) { this.departureTime = departureTime; }
}