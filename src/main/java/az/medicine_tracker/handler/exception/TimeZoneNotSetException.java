package az.medicine_tracker.handler.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.BAD_REQUEST)
public class TimeZoneNotSetException extends RuntimeException {
    public TimeZoneNotSetException(String message) {
        super(message);
    }
}
