package com.suman.airline_management_system;

import com.suman.airline_management_system.model.Flight;
import com.suman.airline_management_system.repository.FlightRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class AirlineManagementSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(AirlineManagementSystemApplication.class, args);
	}

	@Bean
	public CommandLineRunner demo(FlightRepository flightRepository) {
		return (args) -> {
			// Create a test flight object
			Flight sampleFlight = new Flight("AI-101", "Air India", "Mumbai", "New York", "10:00 AM");

			// Save it using our repository
			flightRepository.save(sampleFlight);

			System.out.println("✈️ Test flight saved to H2 Database successfully!");
		};
	}
}