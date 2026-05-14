package mk.finki.lab1b.model.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import org.hibernate.annotations.Immutable;

@Entity
@Table(name = "accommodation_details_view")
@Immutable
@Data
public class AccommodationDetailsView {

    @Id
    @Column(name = "accommodation_id")
    private Long accommodationId;

    @Column(name = "accommodation_name")
    private String accommodationName;

    @Column(name = "category")
    private String category;

    @Column(name = "num_rooms")
    private Integer numRooms;

    @Column(name = "host_full_name")
    private String hostFullName;

    @Column(name = "country_name")
    private String countryName;
}
