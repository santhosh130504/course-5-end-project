package com.jap.lambdas;

import java.util.Comparator;
public class TravelOptionComparator {

    public static <T> Comparator<T> sortByFlightTicketPrice()
    {
        return  Comparator.comparingDouble(option -> {
            if (option instanceof Flight) {
                return ((Flight) option).getPrice();
            } else {
                throw new IllegalArgumentException("Cannot compare different types of travel options");
            }
        });
    }

    public static <T> Comparator<T> sortByAccommodationPricePerNight()
    {
        return  Comparator.comparingDouble(option -> {
            if (option instanceof Accommodation)
            {
                return ((Accommodation) option).getPricePerNight();
            } else
            {
                throw new IllegalArgumentException("Cannot compare different types of travel options");
            }
        });
    }

    public static <T> Comparator<T> sortByRatings()
    {
        return (option1, option2) -> {
            if (option1 instanceof Flight && option2 instanceof Flight){
                return Double.compare(((Flight) option2).getRatings(), ((Flight) option1).getRatings());
            } else if (option1 instanceof Accommodation && option2 instanceof Accommodation) {
                return Double.compare(((Accommodation) option2).getRatings(), ((Accommodation) option1)
                        .getRatings());
            } else {
                throw new IllegalArgumentException("Cannot compare different types of travel options");
            }
        };
    }
}
