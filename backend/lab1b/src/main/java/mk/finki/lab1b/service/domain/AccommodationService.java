package mk.finki.lab1b.service.domain;

import mk.finki.lab1b.model.domain.Accommodation;
import mk.finki.lab1b.model.projections.AccommodationDetailsProjection;
import mk.finki.lab1b.model.projections.AccommodationShortProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

import java.util.List;
import java.util.Optional;

public interface AccommodationService {
    List<Accommodation> findAll();

    List<Accommodation> findAllByRented(Boolean rented);

    Accommodation findById(Long id);

    Accommodation create(Accommodation accommodation);

    Accommodation update(Long id, Accommodation accommodation);

    Accommodation delete(Long id);

    Accommodation rent(Long id);



    Page<Accommodation> findAll(Specification<Accommodation> specification, Pageable pageable);

    Page<AccommodationShortProjection> findAllShort(Pageable pageable);

    Page<AccommodationDetailsProjection> findAllDetailed(Pageable pageable);

    Optional<Accommodation> findByIdWithHostAndCountry(Long id);
}
