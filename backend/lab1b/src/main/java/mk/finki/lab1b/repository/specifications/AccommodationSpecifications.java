package mk.finki.lab1b.repository.specifications;

import mk.finki.lab1b.model.domain.Accommodation;
import mk.finki.lab1b.model.enums.Category;
import org.springframework.data.jpa.domain.Specification;

public class AccommodationSpecifications {

    public static Specification<Accommodation> withCategory(Category category) {
        return (root, query, cb) ->
                category == null ? null : cb.equal(root.get("category"), category);
    }

    public static Specification<Accommodation> withHostId(Long hostId) {
        return (root, query, cb) ->
                hostId == null ? null : cb.equal(root.get("host").get("id"), hostId);
    }

    public static Specification<Accommodation> withCountryName(String countryName) {
        return (root, query, cb) -> {
            if (countryName == null || countryName.isBlank()) {
                return null;
            }

            var hostJoin = root.join("host");
            var countryJoin = hostJoin.join("country");

            return cb.like(
                    cb.lower(countryJoin.get("name")),
                    "%" + countryName.toLowerCase() + "%"
            );
        };
    }

    public static Specification<Accommodation> withMinRooms(Integer minRooms) {
        return (root, query, cb) ->
                minRooms == null ? null : cb.greaterThanOrEqualTo(root.get("numRooms"), minRooms);
    }

    public static Specification<Accommodation> withMaxRooms(Integer maxRooms) {
        return (root, query, cb) ->
                maxRooms == null ? null : cb.lessThanOrEqualTo(root.get("numRooms"), maxRooms);
    }

    public static Specification<Accommodation> withHasFreeRooms(Boolean hasFreeRooms) {
        return (root, query, cb) -> {
            if (hasFreeRooms == null) return null;

            return hasFreeRooms
                    ? cb.greaterThan(root.get("numRooms"), 0)
                    : cb.equal(root.get("numRooms"), 0);
        };
    }
}
