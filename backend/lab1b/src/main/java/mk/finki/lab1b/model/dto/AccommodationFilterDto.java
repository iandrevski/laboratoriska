package mk.finki.lab1b.model.dto;


import mk.finki.lab1b.model.enums.Category;

public record AccommodationFilterDto(
        Category category,
        Long hostId,
        String countryName,
        Integer minRooms,
        Integer maxRooms,
        Boolean hasFreeRooms
) {
}
