package com.suman.airline_management_system.repository;

import com.suman.airline_management_system.model.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FlightRepository extends JpaRepository<Flight, Long> {
    // By extending JpaRepository, Spring automatically gives you:
    // .save(flight) to insert data
    // .findAll() to pull all flights
    // .findById(id) to find a specific flight
    // .deleteById(id) to remove a flight
    // .track() to track the latest cur data of a flight
}