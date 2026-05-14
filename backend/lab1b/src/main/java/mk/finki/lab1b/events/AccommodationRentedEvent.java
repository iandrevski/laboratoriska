package mk.finki.lab1b.events;

public record AccommodationRentedEvent(Long accommodationId,
                                       String accommodationName,
                                       Integer remainingRooms) {
}
