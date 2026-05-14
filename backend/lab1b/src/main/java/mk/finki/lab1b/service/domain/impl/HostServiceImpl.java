package mk.finki.lab1b.service.domain.impl;

import mk.finki.lab1b.model.domain.Host;
import mk.finki.lab1b.model.dto.HostStatsDto;
import mk.finki.lab1b.model.enums.Condition;
import mk.finki.lab1b.model.exceptions.ResourceNotFoundException;
import mk.finki.lab1b.repository.AccommodationRepository;
import mk.finki.lab1b.repository.HostRepository;
import mk.finki.lab1b.service.domain.HostService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HostServiceImpl implements HostService {
    private final HostRepository hostRepository;
    private final AccommodationRepository accommodationRepository;

    public HostServiceImpl(HostRepository hostRepository, AccommodationRepository accommodationRepository) {
        this.hostRepository = hostRepository;
        this.accommodationRepository = accommodationRepository;
    }

    @Override
    public List<Host> findAll() {
        return hostRepository.findAll();
    }

    @Override
    public Host findById(Long id) {
        return hostRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Host with id %d not found!", id)));
    }

    @Override
    public Host create(Host host) {
        return hostRepository.save(host);
    }

    @Override
    public Host update(Long id, Host host) {
        Host existingHost = hostRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Host with id %d not found!", id)));
        existingHost.setName(host.getName());
        existingHost.setSurname(host.getSurname());
        existingHost.setCountry(host.getCountry());
        return hostRepository.save(existingHost);
    }

    @Override
    public Host delete(Long id) {
        Host host = hostRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Host with id %d not found!", id)));
        hostRepository.delete(host);
        return host;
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
