package example.api_webservice_session09.exception;

import example.api_webservice_session09.model.dto.response.ResponseWrapper;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ResponseWrapper<?>> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
        Map<String,String> errors = new HashMap<>();
        ex.getFieldErrors().forEach((fieldError) -> {
            errors.put(fieldError.getField(),fieldError.getDefaultMessage());
        });
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ResponseWrapper.error(errors, "Dữ liệu đầu vào không hợp lệ", HttpStatus.BAD_REQUEST.value()));
    }
    @ExceptionHandler(ResourceConflictException.class)
    public ResponseEntity<ResponseWrapper<?>> handleHttpConflict(ResourceConflictException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(ResponseWrapper.error(ex.getMessage(),"Tài nguyên đã tồn tại", HttpStatus.CONFLICT.value()));
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ResponseWrapper<?>> handleEntityNotFoundException(EntityNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ResponseWrapper.error(ex.getMessage(),"Không tìm thấy dữ liệu", HttpStatus.NOT_FOUND.value()));
    }

    @ExceptionHandler(InvalidFileException.class)
    public ResponseEntity<ResponseWrapper<?>> handleInvalidFileException(InvalidFileException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ResponseWrapper.error(
                        ex.getMessage(),
                        "File tải lên không hợp lệ",
                        HttpStatus.BAD_REQUEST.value()
                ));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ResponseWrapper<?>> handleException(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ResponseWrapper.error(
                        ex.getMessage(),
                        "Lỗi hệ thống",
                        HttpStatus.INTERNAL_SERVER_ERROR.value()
                ));
    }
}
