package com.jap.lambdas;

import java.util.Arrays;
import java.util.Comparator;
import java.util.function.Predicate;

/**
 * Main class for demonstrating travel planner functionalities.
 */
public class TravelPlannerMainDemo {

    public static void main(String[] args) {
        TravelPlannerServiceAccommodation travelPlannerService = initializeTravelPlannerService();
        TravelPlannerFlightsService travelPlannerServiceFlights = initializeTravelPlannerServiceFlight();
        printAllFlights(travelPlannerServiceFlights);
        filterAndPrintFlights(travelPlannerServiceFlights);
        sortByPriceAndPrintFlights(travelPlannerServiceFlights);
        sortByRatingAndPrintFlights(travelPlannerServiceFlights);
        removeFlightAndPrintFlights(travelPlannerServiceFlights);
        printAllAccommodation(travelPlannerService);
        filterAndPrintAccommodation(travelPlannerService);
        sortByPriceAndPrintAccommodation(travelPlannerService);
        sortByRatingAndPrintAccommodation(travelPlannerService);
        filterAccommodationsByAmenity(travelPlannerService, "Pool");
    }

    // Method to initialize TravelPlannerFlightsService
    private static TravelPlannerFlightsService initializeTravelPlannerServiceFlight(){
        TravelPlannerFlightsService travelPlannerServiceFlights = new TravelPlannerFlightsService();
        // Initialize flights
        return travelPlannerServiceFlights;
    }

    // Method to initialize TravelPlannerServiceAccommodation
    private static TravelPlannerServiceAccommodation initializeTravelPlannerService() {
        TravelPlannerServiceAccommodation travelPlannerServiceAccommodation = new TravelPlannerServiceAccommodation();
        // Add accommodations, activities, etc. similarly
        return travelPlannerServiceAccommodation;
    }

    // Method to print all flights
    public static void printAllFlights(TravelPlannerFlightsService travelPlannerServiceFlights) {
        System.out.println("All Flights:");
        // Display all flights
    }

    // Method to filter and print flights with price less than 300
    public static void filterAndPrintFlights(TravelPlannerFlightsService travelPlannerServiceFlights) {
        System.out.println("\nFlights with Price less than 300:");
        // Filter and display flights
    }

    // Method to sort flights by price and print
    public static void sortByPriceAndPrintFlights(TravelPlannerFlightsService travelPlannerServiceFlights) {
        System.out.println("\nFlights Sorted by Price:");
        // Sort and display flights
    }

    // Method to sort flights by rating and print
    public static void sortByRatingAndPrintFlights(TravelPlannerFlightsService travelPlannerServiceFlights){
        System.out.println("\nFlights Sorted by Rating:");
        // Sort and display flights
    }

    // Method to remove a flight and print updated list
    public static void removeFlightAndPrintFlights(TravelPlannerFlightsService travelPlannerServiceFlights){
        System.out.println("Remove flight with Flight no");
        // Remove a flight and display updated list
    }

    // Method to print all accommodations
    public static void printAllAccommodation(TravelPlannerServiceAccommodation travelPlannerService) {
        System.out.println("All Accommodation:");
        // Display all accommodations
    }

    // Method to filter and print accommodations with price less than 300
    public static void filterAndPrintAccommodation(TravelPlannerServiceAccommodation travelPlannerService) {
        System.out.println("\nAccommodation with Price less than 300:");
        // Filter and display accommodations
    }

    // Method to sort accommodations by price and print
    public static void sortByPriceAndPrintAccommodation(TravelPlannerServiceAccommodation travelPlannerService) {
        System.out.println("\nAccommodation Sorted by Price:");
        // Sort and display accommodations
    }

    // Method to sort accommodations by rating and print
    public static void sortByRatingAndPrintAccommodation(TravelPlannerServiceAccommodation travelPlannerService){
        System.out.println("\nAccommodation Sorted by Rating:");
        // Sort and display accommodations
    }

    // Method to filter accommodations by amenity and print
    public static void filterAccommodationsByAmenity(TravelPlannerServiceAccommodation travelPlannerService, String amenity){
        System.out.println("Accommodations with " + amenity + " amenity:");
        // Filter and display accommodations
    }
}
