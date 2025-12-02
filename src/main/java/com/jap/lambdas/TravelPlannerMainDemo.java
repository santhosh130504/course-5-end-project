package com.jap.lambdas;

import java.util.Arrays;
import java.util.Comparator;
import java.util.function.Predicate;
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

    private static TravelPlannerFlightsService initializeTravelPlannerServiceFlight(){
        TravelPlannerFlightsService travelPlannerServiceFlights = new TravelPlannerFlightsService();

        Flight flight1 = new Flight("F1", "Airline1", "Departure1", "Arrival1",  200.0, 4.5);
        Flight flight2 = new Flight("F2", "Airline2", "Departure2", "Arrival2",  300.0, 4.2);
        Flight flight3 = new Flight("F3", "Airline3", "Departure3", "Arrival3",  250.0, 5.0);
        Flight flight4 = new Flight("F4", "Airline4", "Departure4", "Arrival4",  450.0, 3.5);
        Flight flight5 = new Flight("F5", "Airline5", "Departure5", "Arrival5", 300.0, 4.2);
        travelPlannerServiceFlights.addFlight(flight1);
        travelPlannerServiceFlights.addFlight(flight2);
        travelPlannerServiceFlights.addFlight(flight3);
        travelPlannerServiceFlights.addFlight(flight4);
        travelPlannerServiceFlights.addFlight(flight5);
        return travelPlannerServiceFlights;
    }

    private static TravelPlannerServiceAccommodation initializeTravelPlannerService() {
        TravelPlannerServiceAccommodation travelPlannerServiceAccommodation = new TravelPlannerServiceAccommodation();
        Accommodation accommodation1 = new Accommodation("A1", "Hotel1", "Location1", 100.0, 4.0, Arrays.asList("Wifi", "Breakfast"));
        Accommodation accommodation2 = new Accommodation("A2", "Hotel2", "Location2", 120.0, 4.2, Arrays.asList("Pool", "Gym"));
        Accommodation accommodation3 = new Accommodation("A3", "Hotel3", "Location3", 200.0, 4, Arrays.asList("Pool", "Gym"));
        Accommodation accommodation4 = new Accommodation("A4", "Hotel4", "Location4", 150.0, 3.8, Arrays.asList("Pool", "Gym","Breakfast"));

        travelPlannerServiceAccommodation.addAccommodation(accommodation1);
        travelPlannerServiceAccommodation.addAccommodation(accommodation2);
        travelPlannerServiceAccommodation.addAccommodation(accommodation3);
        travelPlannerServiceAccommodation.addAccommodation(accommodation4);

        return travelPlannerServiceAccommodation;
    }

    public static void printAllFlights(TravelPlannerFlightsService travelPlannerServiceFlights)
    {
        System.out.println("All Flights:");
        travelPlannerServiceFlights.getFlights().forEach(System.out::println);
    }

    public static void filterAndPrintFlights(TravelPlannerFlightsService travelPlannerServiceFlights)
    {
        System.out.println("\nFlights with Price less than 300:");
        travelPlannerServiceFlights.filterFlights(flight -> flight.getPrice() < 300)
                .forEach(System.out::println);
    }

    public static void sortByPriceAndPrintFlights(TravelPlannerFlightsService travelPlannerServiceFlights)
    {
        System.out.println("\nFlights Sorted by Price:");
        travelPlannerServiceFlights.sortFlights(TravelOptionComparator.sortByFlightTicketPrice())
                .forEach(System.out::println);
    }

    public static void sortByRatingAndPrintFlights(TravelPlannerFlightsService travelPlannerServiceFlights)
    {
        System.out.println("\nFlights Sorted by Rating:");
        travelPlannerServiceFlights.getFlights().stream().sorted((o1,o2)->
                        Double.compare(o2.getRatings(), o1.getRatings()))
                .forEach(flight -> System.out.println(flight));
    }

    public static void removeFlightAndPrintFlights(TravelPlannerFlightsService travelPlannerServiceFlights)
    {
        System.out.println("Remove flight with Flight no");
        // Remove a flight and display updated list
        boolean remove = travelPlannerServiceFlights.getFlights().removeIf(flight ->
                flight.getId().equalsIgnoreCase("F5"));
        System.out.println(remove);
    }

    public static void printAllAccommodation(TravelPlannerServiceAccommodation travelPlannerService)
    {
        System.out.println("All Accommodation:");
        travelPlannerService.getAccommodations().forEach(System.out::println);
    }

    public static void filterAndPrintAccommodation(TravelPlannerServiceAccommodation travelPlannerService)
    {
        System.out.println("\nAccommodation with Price less than 300:");
        // Filter and display accommodations
        travelPlannerService.getAccommodations().stream().filter(accommodation ->
                accommodation.getPricePerNight()<300).forEach(System.out::println);
    }

    public static void sortByPriceAndPrintAccommodation(TravelPlannerServiceAccommodation travelPlannerService)
    {
        System.out.println("\nAccommodation Sorted by Price:");
        travelPlannerService.getAccommodations().stream()
                .sorted((o1,o2)->
                        Double.compare(o1.getPricePerNight(), o2.getPricePerNight()))
                .forEach(accommodation -> System.out.println(accommodation));
    }

    public static void sortByRatingAndPrintAccommodation(TravelPlannerServiceAccommodation travelPlannerService)
    {
        System.out.println("\nAccommodation Sorted by Rating:");
        travelPlannerService.getAccommodations().stream()
                .sorted((o1,o2)-> Double.compare(o2.getRatings(), o1.getRatings()))
                .forEach(accommodation -> System.out.println(accommodation));
    }

    public static void filterAccommodationsByAmenity(TravelPlannerServiceAccommodation travelPlannerService,
                                                     String amenity)
    {
        System.out.println("Accommodations with " + amenity + " amenity:");
        travelPlannerService.filterAccommodationsByAmenity(amenity).forEach(System.out::println);
    }
}
