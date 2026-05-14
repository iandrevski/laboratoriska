package mk.finki.lab1b.model.projections;

import mk.finki.lab1b.model.enums.Category;

public interface AccommodationShortProjection {
    Long getId();
    String getName();
    Category getCategory();
    Integer getNumRooms();
}
