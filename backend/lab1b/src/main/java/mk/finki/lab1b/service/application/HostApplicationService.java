package mk.finki.lab1b.service.application;

import mk.finki.lab1b.model.dto.CreateHostDto;
import mk.finki.lab1b.model.dto.DisplayHostDto;
import mk.finki.lab1b.model.dto.HostStatsDto;

import java.util.List;

public interface HostApplicationService {
    List<DisplayHostDto> findAll();

    DisplayHostDto findById(Long id);

    DisplayHostDto create(CreateHostDto createHostDto);

    DisplayHostDto update(Long id, CreateHostDto createHostDto);

    DisplayHostDto delete(Long id);

    HostStatsDto countStats(Long id);
}
