package mk.finki.lab1b.service.application.impl;

import mk.finki.lab1b.model.domain.Accommodation;
import mk.finki.lab1b.model.domain.Host;
import mk.finki.lab1b.model.dto.CreateAccommodationDto;
import mk.finki.lab1b.model.dto.DisplayAccommodationDto;
import mk.finki.lab1b.model.enums.Category;
import mk.finki.lab1b.model.projections.AccommodationDetailsProjection;
import mk.finki.lab1b.model.projections.AccommodationShortProjection;
import mk.finki.lab1b.model.projections.PopularAccommodationProjection;
import mk.finki.lab1b.model.projections.PopularHostProjection;
import mk.finki.lab1b.repository.ActivityRepository;
import mk.finki.lab1b.repository.specifications.AccommodationSpecifications;
import mk.finki.lab1b.service.application.AccommodationApplicationService;
import mk.finki.lab1b.service.domain.AccommodationService;
import mk.finki.lab1b.service.domain.HostService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AccommodationApplicationServiceImpl implements AccommodationApplicationService {
    private final AccommodationService accommodationService;
    private final HostService hostService;
    private final ActivityRepository activityRepository;

    public AccommodationApplicationServiceImpl(AccommodationService accommodationService, HostService hostService, ActivityRepository activityRepository) {
        this.accommodationService = accommodationService;
        this.hostService = hostService;
        this.activityRepository = activityRepository;
    }

    @Override
    public List<DisplayAccommodationDto> findAll() {
        return DisplayAccommodationDto.from(accommodationService.findAll());
    }

    @Override
    public List<DisplayAccommodationDto> findAllByRented(Boolean rented) {
        return DisplayAccommodationDto.from(accommodationService.findAllByRented(rented));
    }

    @Override
    public DisplayAccommodationDto findById(Long id) {
        Accommodation accommodation = accommodationService.findById(id);
        return DisplayAccommodationDto.from(accommodation);
    }

    @Override
    public DisplayAccommodationDto create(CreateAccommodationDto createAccommodationDto) {
        Host host = hostService.findById(createAccommodationDto.hostId());
        return DisplayAccommodationDto.from(accommodationService.create(createAccommodationDto.toAccommodation(host)));
    }

    @Override
    public DisplayAccommodationDto update(Long id, CreateAccommodationDto createAccommodationDto) {
        Host host = hostService.findById(createAccommodationDto.hostId());
        return DisplayAccommodationDto.from(accommodationService.update(id, createAccommodationDto.toAccommodation(host)));
    }

    @Override
    public DisplayAccommodationDto delete(Long id) {
        return DisplayAccommodationDto.from(accommodationService.delete(id));
    }

    @Override
    public DisplayAccommodationDto rent(Long id) {
        return DisplayAccommodationDto.from(accommodationService.rent(id));
    }

    @Override
    public Page<DisplayAccommodationDto> findAll(String category, Long hostId, String countryName, Integer minRooms, Integer maxRooms, Boolean hasFreeRooms, Pageable pageable) {
        Category parsedCategory = category != null ? Category.valueOf(category) : null;

        Specification<Accommodation> spec = Specification
                .where(AccommodationSpecifications.withCategory(parsedCategory))
                .and(AccommodationSpecifications.withHostId(hostId))
                .and(AccommodationSpecifications.withCountryName(countryName))
                .and(AccommodationSpecifications.withMinRooms(minRooms))
                .and(AccommodationSpecifications.withMaxRooms(maxRooms))
                .and(AccommodationSpecifications.withHasFreeRooms(hasFreeRooms));

        return accommodationService.findAll(spec, pageable)
                .map(DisplayAccommodationDto::from);    }

    @Override
    public Page<AccommodationShortProjection> findAllShort(Pageable pageable) {
        return accommodationService.findAllShort(pageable);
    }

    @Override
    public Page<AccommodationDetailsProjection> findAllDetailed(Pageable pageable) {
        return accommodationService.findAllDetailed(pageable);
    }

    @Override
    public Optional<DisplayAccommodationDto> findByIdWithHostAndCountry(Long id) {
        return accommodationService.findByIdWithHostAndCountry(id)
                .map(DisplayAccommodationDto::from);    }

    @Override
    public List<PopularAccommodationProjection> findMostPopularAccommodations() {
        return activityRepository.findMostPopularAccommodations();
    }

    @Override
    public List<PopularHostProjection> findMostPopularHosts() {
        return activityRepository.findMostPopularHosts();
    }
}
