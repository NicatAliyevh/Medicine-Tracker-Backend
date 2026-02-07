package az.medicine_tracker.model.dto.shared;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;
import java.time.LocalDateTime;

@Builder
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SuccessResponse<T> {
    @Builder.Default
    int statusCode = HttpStatus.OK.value();
    @Builder.Default
    HttpStatus status = HttpStatus.OK;
    @Builder.Default
    LocalDateTime timestamp = LocalDateTime.now();
    String message;
    T data;

    public static SuccessResponse<Void> of(String message) {
        return SuccessResponse.<Void>builder()
                .message(message)
                .build();
    }

    public static <T> SuccessResponse<T> of(T data, String message) {
        return SuccessResponse.<T>builder()
                .message(message)
                .data(data)
                .build();
    }
}
