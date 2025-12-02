package com.jap.lambdas;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class TravelPlannerFlightsService
{
    private List<Flight> flights;
    public TravelPlannerFlightsService()
    {
        flights = new ArrayList<>();
    }

    public void addFlight(Flight flight) {
        flights.add(flight);
    }

    public boolean removeFlight(String flightId)
    {
        return flights.removeIf(flight -> flight.getId().equals(flightId));
    }

    public List<Flight> getFlights() {
        List<Flight> list = new ArrayList<>();
        for (Flight f : flights) {
            if (f != null) {
                list.add(f);
            }
        }
        return list;
    }

    public List<Flight> filterFlights(Predicate<Flight> predicate) {

        return flights.stream().filter(predicate).collect(Collectors.toList());
    }

    public List<Flight> sortFlights(Comparator<Flight> comparator)
    {

        return flights.stream().sorted(comparator).collect(Collectors.toList());
    }

    public Comparator<Flight> sortByTicketPrice()
    {
        Comparator<Flight> camp=(o1, o2) -> {
            return (o1.getPrice()>o2.getPrice())?1:(o2.getPrice()> o1.getPrice())?-1:0;
        };
        return camp;
    }

    public Comparator<Flight> sortByDepartureTime()
    {

        Comparator<Flight> byDeparture = Comparator.comparing(Flight::getDepartureAirport);
        return byDeparture;
    }

    public Comparator<Flight> sortByArrivalTime()
    {
        Comparator<Flight> byArrivalTime = Comparator.comparing(Flight::getArrivalAirport);
        return byArrivalTime;
    }
}
