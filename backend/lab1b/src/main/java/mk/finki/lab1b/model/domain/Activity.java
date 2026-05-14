package mk.finki.lab1b.model.domain;

import jakarta.persistence.*;
import lombok.*;
import mk.finki.lab1b.model.enums.ActivityType;

import java.time.LocalDateTime;

@Entity
@Table(name = "activities")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Activity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String accommodationName;

    private LocalDateTime eventTime;

    @Enumerated(EnumType.STRING)
    private ActivityType eventType;
}
