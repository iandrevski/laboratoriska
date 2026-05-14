package mk.finki.lab1b.web.controller;

import jakarta.validation.Valid;
import mk.finki.lab1b.model.dto.CreateCountryDto;
import mk.finki.lab1b.model.dto.DisplayCountryDto;
import mk.finki.lab1b.service.application.CountryApplicationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/countries")
public class CountryController {
    private final CountryApplicationService countryApplicationService;

    public CountryController(CountryApplicationService countryApplicationService) {
        this.countryApplicationService = countryApplicationService;
    }

    @GetMapping
    public ResponseEntity<List<DisplayCountryDto>> findAll() {
        return ResponseEntity.ok(countryApplicationService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DisplayCountryDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(countryApplicationService.findById(id));
    }

    @PostMapping("/add")
    public ResponseEntity<DisplayCountryDto> create(@RequestBody @Valid CreateCountryDto createCountryDto) {
        return ResponseEntity.ok(countryApplicationService.create(createCountryDto));
    }

    @PutMapping("/edit/{id}")
    public ResponseEntity<DisplayCountryDto> update(
            @PathVariable Long id,
            @RequestBody @Valid CreateCountryDto createCountryDto) {
        return ResponseEntity.ok(countryApplicationService.update(id, createCountryDto));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<DisplayCountryDto> delete(@PathVariable Long id) {
        return ResponseEntity.ok(countryApplicationService.delete(id));
    }
}