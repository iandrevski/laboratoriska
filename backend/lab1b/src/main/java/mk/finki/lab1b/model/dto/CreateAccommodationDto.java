package mk.finki.lab1b.model.dto;

import jakarta.validation.constraints.Positive;
import mk.finki.lab1b.model.domain.Accommodation;
import mk.finki.lab1b.model.domain.Host;
import mk.finki.lab1b.model.enums.Category;
import mk.finki.lab1b.model.enums.Condition;

public record CreateAccommodationDto(
        String name,
        Category category,
        Long hostId,
        Condition condition,
        @Positive
        Integer numRooms,
        Boolean rented
) {
    public Accommodation toAccommodation(Host host) {
        return new Accommodation(name, category, host, condition, numRooms, rented);
    }
}
