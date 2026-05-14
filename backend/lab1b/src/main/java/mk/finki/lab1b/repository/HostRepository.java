package mk.finki.lab1b.repository;

import mk.finki.lab1b.model.domain.Accommodation;
import mk.finki.lab1b.model.domain.Host;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HostRepository extends JpaRepository<Host, Long> {

}
