package mk.finki.lab1b.repository;

import mk.finki.lab1b.model.domain.Accommodation;
import mk.finki.lab1b.model.enums.Condition;
import mk.finki.lab1b.model.projections.AccommodationDetailsProjection;
import mk.finki.lab1b.model.projections.AccommodationShortProjection;
import mk.finki.lab1b.model.projections.PopularAccommodationProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AccommodationRepository extends JpaRepository<Accommodation, Long> {
    List<Accommodation> findAccommodationByRented(Boolean rented);

    Long countByHost_IdAndRented(Long hostId, Boolean rented);
    Long countByHost_IdAndCondition(Long hostId, Condition condition);

    @EntityGraph(attributePaths = {"host", "host.country"})
    Page<Accommodation> findAll(org.springframework.data.jpa.domain.Specification<Accommodation> spec, Pageable pageable);
    Page<AccommodationShortProjection> findAllBy(Pageable pageable);

    @Query("""
    select 
        a.id as id,
        a.name as name,
        a.category as category,
        a.numRooms as numRooms,
        concat(h.name, ' ', h.surname) as hostFullName,
        c.name as hostCountry
    from Accommodation a
    join a.host h
    join h.country c
""")
    Page<AccommodationDetailsProjection> findAllDetailedProjected(Pageable pageable);

    @EntityGraph(attributePaths = {"host", "host.country"})
    @Query("select a from Accommodation a where a.id = :id")
    Optional<Accommodation> findByIdWithHostAndCountry(@Param("id") Long id);

}
