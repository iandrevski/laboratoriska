package mk.finki.lab1b.model.exceptions;

public class AccommodationNotAvailableException extends RuntimeException{
    public AccommodationNotAvailableException(Long id) {
        super(String.format("Accommodation with id %d is already rented!", id));
    }
}
