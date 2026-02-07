package az.medicine_tracker.utils.common;


import az.medicine_tracker.handler.exception.InvalidUuidFormatException;
import lombok.experimental.UtilityClass;
import java.util.UUID;

@UtilityClass
public class UuidUtils {
    public static UUID parse(String uuidString) {
        try {
            return UUID.fromString(uuidString.trim());
        } catch (IllegalArgumentException exception) {
            throw new InvalidUuidFormatException("It is not a valid UUID format!");
        }
    }
}
