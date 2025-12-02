package com.jap.lambdas;
import java.util.Comparator;
import java.util.List;
import java.util.ArrayList;
import java.util.function.Predicate;
import java.util.stream.Collectors;
public class TravelPlannerServiceAccommodation {
    private List<Accommodation> accommodations;
    public TravelPlannerServiceAccommodation() {
        this.accommodations = new ArrayList<>();
    }

    public void addAccommodation(Accommodation accommodation)
    {
        accommodations.add(accommodation);
    }

    public boolean removeAccommodation(String accommodationId)
    {

        return this.accommodations.removeIf(accommodation ->
                accommodation.getId().equals(accommodationId));
    }

    public List<Accommodation> getAccommodations()
    {
        List<Accommodation> list= new ArrayList<>();
        for(Accommodation a:accommodations){
            if(a!=null){
                list.add(a);
            }
        }
        return list;
    }

    public List<Accommodation> filterAccommodations(Predicate<Accommodation> predicate)
    {
        List<Accommodation> list = new ArrayList<>();
        list = accommodations.stream().filter(predicate).collect(Collectors.toList());
        return list;
    }

    public List<Accommodation> sortAccommodations(Comparator<Accommodation> comparator)
    {
        return accommodations.stream().sorted(comparator).collect(Collectors.toList());
    }

    public List<Accommodation> filterAccommodationsByAmenity(String amenity)
    {

        Predicate<Accommodation> hasAmenity = accommodation ->
                accommodation.getAmenities().contains(amenity);
        return filterAccommodations(hasAmenity);
    }
}
