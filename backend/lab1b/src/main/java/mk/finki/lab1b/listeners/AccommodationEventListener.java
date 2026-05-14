package mk.finki.lab1b.listeners;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import mk.finki.lab1b.events.AccommodationRentedEvent;
import mk.finki.lab1b.model.domain.Activity;
import mk.finki.lab1b.model.enums.ActivityType;
import mk.finki.lab1b.repository.ActivityRepository;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Slf4j
@Component
@RequiredArgsConstructor
public class AccommodationEventListener {

    private final ActivityRepository activityRepository;

    @EventListener
    public void handleAccommodationRented(AccommodationRentedEvent event) {
        log.info("Accommodation rented: {} (remaining rooms: {})",
                event.accommodationName(),
                event.remainingRooms());

        activityRepository.save(
                Activity.builder()
                        .accommodationName(event.accommodationName())
                        .eventTime(LocalDateTime.now())
                        .eventType(ActivityType.RENTED)
                        .build()
        );

        if (event.remainingRooms() == 0) {
            log.info("Accommodation is now fully booked: {}", event.accommodationName());

            activityRepository.save(
                    Activity.builder()
                            .accommodationName(event.accommodationName())
                            .eventTime(LocalDateTime.now())
                            .eventType(ActivityType.FULLY_BOOKED)
                            .build()
            );
        }
    }
}