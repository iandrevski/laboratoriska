package mk.finki.lab1b.web.controller;

import jakarta.validation.Valid;
import mk.finki.lab1b.model.dto.CreateHostDto;
import mk.finki.lab1b.model.dto.DisplayHostDto;
import mk.finki.lab1b.model.dto.HostStatsDto;
import mk.finki.lab1b.service.application.HostApplicationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/hosts")
public class HostController {
    private final HostApplicationService hostApplicationService;

    public HostController(HostApplicationService hostApplicationService) {
        this.hostApplicationService = hostApplicationService;
    }

    @GetMapping
    public ResponseEntity<List<DisplayHostDto>> findAll() {
        return ResponseEntity.ok(hostApplicationService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DisplayHostDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(hostApplicationService.findById(id));
    }

    @PostMapping("/add")
    public ResponseEntity<DisplayHostDto> create(@RequestBody @Valid CreateHostDto createHostDto) {
        return ResponseEntity.ok(hostApplicationService.create(createHostDto));
    }

    @PutMapping("/edit/{id}")
    public ResponseEntity<DisplayHostDto> update(
            @PathVariable Long id,
            @RequestBody @Valid CreateHostDto createHostDto) {
        return ResponseEntity.ok(hostApplicationService.update(id, createHostDto));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<DisplayHostDto> delete(@PathVariable Long id) {
        return ResponseEntity.ok(hostApplicationService.delete(id));
    }

    @GetMapping("host/{id}/stats")
    public ResponseEntity<HostStatsDto> getHostStats(@PathVariable Long id) {
        return ResponseEntity.ok(hostApplicationService.countStats(id));
    }
}
