package mk.finki.lab1b.model.projections;

import mk.finki.lab1b.model.enums.Category;

public interface AccommodationDetailsProjection {
    Long getId();
    String getName();
    Category getCategory();
    Integer getNumRooms();
    String getHostFullName();
    String getHostCountry();
}