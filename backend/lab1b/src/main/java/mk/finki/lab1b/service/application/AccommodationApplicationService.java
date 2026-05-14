package mk.finki.lab1b.service.application;

import mk.finki.lab1b.model.dto.CreateAccommodationDto;
import mk.finki.lab1b.model.dto.DisplayAccommodationDto;
import mk.finki.lab1b.model.projections.AccommodationDetailsProjection;
import mk.finki.lab1b.model.projections.AccommodationShortProjection;
import mk.finki.lab1b.model.projections.PopularAccommodationProjection;
import mk.finki.lab1b.model.projections.PopularHostProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface AccommodationApplicationService {
    List<DisplayAccommodationDto> findAll();

    List<DisplayAccommodationDto> findAllByRented(Boolean rented);

    DisplayAccommodationDto findById(Long id);

    DisplayAccommodationDto create(CreateAccommodationDto createAccommodationDto);

    DisplayAccommodationDto update(Long id, CreateAccommodationDto createAccommodationDto);

    DisplayAccommodationDto delete(Long id);

    DisplayAccommodationDto rent(Long id);

    Page<DisplayAccommodationDto> findAll(
            String category,
            Long hostId,
            String countryName,
            Integer minRooms,
            Integer maxRooms,
            Boolean hasFreeRooms,
            Pageable pageable
    );

    Page<AccommodationShortProjection> findAllShort(Pageable pageable);

    Page<AccommodationDetailsProjection> findAllDetailed(Pageable pageable);

    Optional<DisplayAccommodationDto> findByIdWithHostAndCountry(Long id);

    List<PopularAccommodationProjection> findMostPopularAccommodations();

    List<PopularHostProjection> findMostPopularHosts();
}
