package com.jap.lambdas;

import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;

public class TravelPlannerFlightsService {

    private List<Flight> flights;

    // Constructor
    public TravelPlannerFlightsService() {
        // Initialize the flights list
    }

    // Method to add a flight
    public void addFlight(Flight flight) {
        // Add the provided flight to the flights list
        // Implement logic here
    }

    //Method to remove a flight
      public boolean removeFlight(String flightId) {
        // Remove the flight with the specified id from the flights list if present
        // Implement logic here
        return false;
    }

     // Method to get all flights
    public List<Flight> getFlights() {
        // Return all flights in the flights list
        // Implement logic here
        return null;
    }

    // Method to filter flights based on predicate
    public List<Flight> filterFlights(Predicate<Flight> predicate) {
        // Filter flights based on the provided predicate and return the filtered list
        // Implement logic here
        return null;
    }

   //Method to sort a flight using comparators
    public List<Flight> sortFlights(Comparator<Flight> comparator) {
        // Sort flights using the provided comparator and return the sorted list
        // Implement logic here
        return null;
    }

    //Comparator for sorting flights by ticket price.
    public Comparator<Flight> sortByTicketPrice() {
        // Implement comparator logic here
        return null;
    }

    // Comparator for sorting flights by departure time.
    public Comparator<Flight> sortByDepartureTime() {
        // Implement comparator logic here
        return null;
    }

    // Comparator for sorting flights by arrival time.
     public Comparator<Flight> sortByArrivalTime() {
        // Implement comparator logic here
        return null;
    }
}
