package com.jap.lambdas;

import java.util.List;

/**
 * Represents an accommodation option.
 */
public class Accommodation {
    private String id;
    private String name;
    private String location;
    private double pricePerNight;
    private double ratings;
    private List<String> amenities;

    public Accommodation(String id, String name, String location, double pricePerNight,
                         double ratings, List<String> amenities) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.pricePerNight = pricePerNight;
        this.ratings = ratings;
        this.amenities = amenities;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setPricePerNight(double pricePerNight) {
        this.pricePerNight = pricePerNight;
    }

    public double getRatings() {
        return ratings;
    }

    public void setRatings(double ratings) {
        this.ratings = ratings;
    }

    public List<String> getAmenities() {
        return amenities;
    }

    public void setAmenities(List<String> amenities) {
        this.amenities = amenities;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public boolean hasAmenity(String amenity)
    {
        return amenities.contains(amenity);
    }

    public void addAmenity(String amenity)
    {
        if (!amenities.contains(amenity)) {
            amenities.add(amenity);
        }
    }
    public String toString() {
        return "Accommodation{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", location='" + location + '\'' +
                ", pricePerNight=" + pricePerNight +
                ", ratings=" + ratings +
                ", amenities=" + amenities +
                '}';
    }

}
