package mk.finki.lab1b.service.domain;

import mk.finki.lab1b.model.domain.Country;

import java.util.List;

public interface CountryService {
    List<Country> findAll();

    Country findById(Long id);

    Country create(Country country);

    Country update(Long id, Country country);

    Country delete(Long id);
}
