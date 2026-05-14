package mk.finki.lab1b.web.controller;

import jakarta.validation.Valid;
import mk.finki.lab1b.model.dto.CreateAccommodationDto;
import mk.finki.lab1b.model.dto.DisplayAccommodationDto;
import mk.finki.lab1b.model.projections.AccommodationDetailsProjection;
import mk.finki.lab1b.model.projections.AccommodationShortProjection;
import mk.finki.lab1b.model.projections.PopularAccommodationProjection;
import mk.finki.lab1b.model.projections.PopularHostProjection;
import mk.finki.lab1b.service.application.AccommodationApplicationService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/accommodations")
public class AccommodationController {
    private final AccommodationApplicationService accommodationApplicationService;

    public AccommodationController(AccommodationApplicationService accommodationApplicationService) {
        this.accommodationApplicationService = accommodationApplicationService;
    }

    @GetMapping
    public ResponseEntity<List<DisplayAccommodationDto>> findAll(@RequestParam(required = false) String category,
                                                                 @RequestParam(required = false) Long hostId,
                                                                 @RequestParam(required = false) String countryName,
                                                                 @RequestParam(required = false) Integer minRooms,
                                                                 @RequestParam(required = false) Integer maxRooms,
                                                                 @RequestParam(required = false) Boolean hasFreeRooms,
                                                                 @RequestParam(defaultValue = "0") int page,
                                                                 @RequestParam(defaultValue = "5") int size,
                                                                 @RequestParam(defaultValue = "name") String sortBy,
                                                                 @RequestParam(defaultValue = "asc") String direction) {
        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return ResponseEntity.ok(
                accommodationApplicationService.findAll(
                        category,
                        hostId,
                        countryName,
                        minRooms,
                        maxRooms,
                        hasFreeRooms,
                        pageable
                ).getContent()
        );
    }

    @GetMapping("/rented/{rented}")
    public ResponseEntity<List<DisplayAccommodationDto>> findAllByRented(@PathVariable Boolean rented) {
        return ResponseEntity.ok(accommodationApplicationService.findAllByRented(rented));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DisplayAccommodationDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(accommodationApplicationService.findById(id));
    }

    @PostMapping("/add")
    public ResponseEntity<DisplayAccommodationDto> create(@RequestBody @Valid CreateAccommodationDto createAccommodationDto) {
        return ResponseEntity.ok(accommodationApplicationService.create(createAccommodationDto));
    }

    @PutMapping("/edit/{id}")
    public ResponseEntity<DisplayAccommodationDto> update(
            @PathVariable Long id,
            @RequestBody @Valid CreateAccommodationDto createAccommodationDto) {
        return ResponseEntity.ok(accommodationApplicationService.update(id, createAccommodationDto));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<DisplayAccommodationDto> delete(@PathVariable Long id) {
        return ResponseEntity.ok(accommodationApplicationService.delete(id));
    }

    @PostMapping("/rent/{id}")
    public ResponseEntity<DisplayAccommodationDto> rent(@PathVariable Long id) {
        return ResponseEntity.ok(accommodationApplicationService.rent(id));
    }

    @GetMapping("/projection/short")
    public ResponseEntity<Page<AccommodationShortProjection>> findAllShort(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ) {
        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return ResponseEntity.ok(accommodationApplicationService.findAllShort(pageable));
    }

    @GetMapping("/projection/details")
    public ResponseEntity<Page<AccommodationDetailsProjection>> findAllDetailed(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ) {
        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return ResponseEntity.ok(accommodationApplicationService.findAllDetailed(pageable));
    }

    @GetMapping("/find/{id}")
    public ResponseEntity<DisplayAccommodationDto> findByIdWithHostAndCountry(@PathVariable Long id) {
        return accommodationApplicationService.findByIdWithHostAndCountry(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/popular/accommodations")
    public List<PopularAccommodationProjection> mostPopularAccommodations() {
        return accommodationApplicationService.findMostPopularAccommodations();
    }

    @GetMapping("/popular/hosts")
    public List<PopularHostProjection> mostPopularHosts() {
        return accommodationApplicationService.findMostPopularHosts();
    }
}
