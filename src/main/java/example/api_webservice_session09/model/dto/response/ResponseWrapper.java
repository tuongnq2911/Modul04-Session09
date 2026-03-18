package example.api_webservice_session09.model.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class ResponseWrapper <T>{
    private int httpCode;
    private boolean success;
    private String message;
    private T data;
    private Object errors;
    private LocalDateTime timestamp;

    public static <T> ResponseWrapper<T> success(T data, String message,int httpCode) {
        return ResponseWrapper.<T>builder()
                .httpCode(httpCode)
                .success(true)
                .message(message)
                .data(data)
                .errors(null)
                .timestamp(LocalDateTime.now())
                .build();
    }

    public static <T> ResponseWrapper<T> error(Object error, String message,int httpCode) {
        return ResponseWrapper.<T>builder()
                .httpCode(httpCode)
                .success(false)
                .message(message)
                .data(null)
                .errors(error)
                .timestamp(LocalDateTime.now())
                .build();
    }

}
