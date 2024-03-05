package com.jap.lambdas;

import java.util.List;

/**
 * Represents an accommodation option.
 */
public class Accommodation {

    // Declare attributes: id, name, location, pricePerNight, ratings, amenities


    // Constructor
    public Accommodation(String id, String name, String location, double pricePerNight,
                         double ratings, List<String> amenities) {
        // Initialize attributes with provided values
    }

    // create the Getters and Setters


    //modify the return statement to return the price.
    public double getPricePerNight() {
        return 0.0;
    }


    // Method to check if accommodation has a specific amenity
    public boolean hasAmenity(String amenity) {
        // Implement logic to check if the accommodation has the specified amenity
        return false;
    }

    // Method to add an amenity
    public void addAmenity(String amenity) {
        // Implement logic to add the specified amenity to the accommodation
    }

    // toString method

}
