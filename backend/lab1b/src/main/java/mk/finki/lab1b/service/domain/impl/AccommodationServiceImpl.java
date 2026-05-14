package mk.finki.lab1b.service.domain.impl;

import mk.finki.lab1b.model.domain.Accommodation;
import mk.finki.lab1b.model.exceptions.AccommodationNotAvailableException;
import mk.finki.lab1b.model.exceptions.ResourceNotFoundException;
import mk.finki.lab1b.model.projections.AccommodationDetailsProjection;
import mk.finki.lab1b.model.projections.AccommodationShortProjection;
import mk.finki.lab1b.model.projections.PopularAccommodationProjection;
import mk.finki.lab1b.model.projections.PopularHostProjection;
import mk.finki.lab1b.repository.AccommodationRepository;
import mk.finki.lab1b.service.domain.AccommodationService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Optional;

@Service
public class AccommodationServiceImpl implements AccommodationService {

    private final AccommodationRepository accommodationRepository;

    public AccommodationServiceImpl(AccommodationRepository accommodationRepository) {
        this.accommodationRepository = accommodationRepository;
    }

    @Override
    public List<Accommodation> findAll() {
        return accommodationRepository.findAll();
    }

    @Override
    public List<Accommodation> findAllByRented(Boolean rented) {
        return accommodationRepository.findAccommodationByRented(rented);
    }

    @Override
    public Accommodation findById(Long id) {
        return accommodationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Accommodation with id %d not found!", id)));
    }

    @Override
    public Accommodation create(Accommodation accommodation) {
        return accommodationRepository.save(accommodation);
    }

    @Override
    public Accommodation update(Long id, Accommodation accommodation) {
        Accommodation existingAccommodation = accommodationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Accommodation with id %d not found!", id)));
        existingAccommodation.setName(accommodation.getName());
        existingAccommodation.setCategory(accommodation.getCategory());
        existingAccommodation.setHost(accommodation.getHost());
        existingAccommodation.setNumRooms(accommodation.getNumRooms());
        return accommodationRepository.save(existingAccommodation);
    }

    @Override
    public Accommodation delete(Long id) {
        Accommodation accommodation = accommodationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Accommodation with id %d not found!", id)));
        accommodationRepository.delete(accommodation);
        return accommodation;
    }

    @Override
    public Accommodation rent(Long id) {
        Accommodation accommodation = accommodationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Accommodation with id %d is not found!", id)));

        if(accommodation.getRented()) {
            throw new AccommodationNotAvailableException(id);
        }
        accommodation.setRented(true);
        return accommodationRepository.save(accommodation);
    }

    @Override
    public Page<Accommodation> findAll(Specification<Accommodation> specification, Pageable pageable) {
        return accommodationRepository.findAll(specification, pageable);
    }

    @Override
    public Page<AccommodationShortProjection> findAllShort(Pageable pageable) {
        return accommodationRepository.findAllBy(pageable);
    }

    @Override
    public Page<AccommodationDetailsProjection> findAllDetailed(Pageable pageable) {
        return accommodationRepository.findAllDetailedProjected(pageable);
    }

    @Override
    public Optional<Accommodation> findByIdWithHostAndCountry(Long id) {
        return accommodationRepository.findByIdWithHostAndCountry(id);
    }


}
