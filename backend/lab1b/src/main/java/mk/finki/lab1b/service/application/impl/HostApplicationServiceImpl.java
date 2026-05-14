package mk.finki.lab1b.service.application.impl;

import mk.finki.lab1b.model.domain.Country;
import mk.finki.lab1b.model.dto.CreateHostDto;
import mk.finki.lab1b.model.dto.DisplayHostDto;
import mk.finki.lab1b.model.dto.HostStatsDto;
import mk.finki.lab1b.model.enums.Condition;
import mk.finki.lab1b.repository.AccommodationRepository;
import mk.finki.lab1b.service.application.HostApplicationService;
import mk.finki.lab1b.service.domain.CountryService;
import mk.finki.lab1b.service.domain.HostService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HostApplicationServiceImpl implements HostApplicationService {
    private final HostService hostService;
    private final CountryService countryService;
    private final AccommodationRepository accommodationRepository;

    public HostApplicationServiceImpl(HostService hostService, CountryService countryService, AccommodationRepository accommodationRepository) {
        this.hostService = hostService;
        this.countryService = countryService;
        this.accommodationRepository = accommodationRepository;
    }

    @Override
    public List<DisplayHostDto> findAll() {
        return DisplayHostDto.from(hostService.findAll());
    }

    @Override
    public DisplayHostDto findById(Long id) {
        return DisplayHostDto.from(hostService.findById(id));
    }

    @Override
    public DisplayHostDto create(CreateHostDto createHostDto) {
        Country country = countryService.findById(createHostDto.countryId());
        return DisplayHostDto.from(hostService.create(createHostDto.toHost(country)));
    }

    @Override
    public DisplayHostDto update(Long id, CreateHostDto createHostDto) {
        Country country = countryService.findById(createHostDto.countryId());
        return DisplayHostDto.from(hostService.update(id, createHostDto.toHost(country)));
    }

    @Override
    public DisplayHostDto delete(Long id) {
        return DisplayHostDto.from(hostService.delete(id));
    }

    @Override
    public HostStatsDto countStats(Long id) {
        Long good = accommodationRepository.countByHost_IdAndCondition(id, Condition.GOOD);
        Long bad = accommodationRepository.countByHost_IdAndCondition(id, Condition.BAD);
        Long rented = accommodationRepository.countByHost_IdAndRented(id, true);
        Long available = accommodationRepository.countByHost_IdAndRented(id, false);

        return new HostStatsDto(good, bad, rented, available);
    }
}
