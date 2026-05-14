package mk.finki.lab1b.repository;

import mk.finki.lab1b.model.domain.Activity;
import mk.finki.lab1b.model.projections.PopularAccommodationProjection;
import mk.finki.lab1b.model.projections.PopularHostProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ActivityRepository extends JpaRepository<Activity, Long> {
    @Query("""
    SELECT 
        concat(h.name, ' ', h.surname) as hostFullName,
        COUNT(act) as reservations
    FROM Activity act
    JOIN Accommodation a ON act.accommodationName = a.name
    JOIN a.host h
    WHERE act.eventType = 'RENTED'
    GROUP BY h.name, h.surname
    ORDER BY reservations DESC
""")
    List<PopularHostProjection> findMostPopularHosts();

    @Query("""
    SELECT 
        a.accommodationName as accommodationName,
        COUNT(a) as reservations
    FROM Activity a
    WHERE a.eventType = 'RENTED'
    GROUP BY a.accommodationName
    ORDER BY reservations DESC
""")
    List<PopularAccommodationProjection> findMostPopularAccommodations();

}
