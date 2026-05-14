package mk.finki.lab1b.repository;

import mk.finki.lab1b.model.domain.AccommodationDetailsView;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccommodationDetailsViewRepository extends JpaRepository<AccommodationDetailsView, Long> {
}
