package mk.finki.lab1b.service.domain;

import mk.finki.lab1b.model.domain.Host;
import mk.finki.lab1b.model.dto.HostStatsDto;

import java.util.List;

public interface HostService {
    List<Host> findAll();

    Host findById(Long id);

    Host create(Host host);

    Host update(Long id, Host host);

    Host delete(Long id);

    HostStatsDto countStats(Long id);
}
