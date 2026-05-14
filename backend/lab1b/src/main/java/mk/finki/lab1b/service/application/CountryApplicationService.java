package mk.finki.lab1b.service.application;

import mk.finki.lab1b.model.dto.CreateCountryDto;
import mk.finki.lab1b.model.dto.DisplayCountryDto;

import java.util.List;

public interface CountryApplicationService {
    List<DisplayCountryDto> findAll();

    DisplayCountryDto findById(Long id);

    DisplayCountryDto create(CreateCountryDto createCountryDto);

    DisplayCountryDto update(Long id, CreateCountryDto createCountryDto);

    DisplayCountryDto delete(Long id);
}
