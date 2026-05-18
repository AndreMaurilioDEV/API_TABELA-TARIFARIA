package ras.AguaTarifaAPI.advice;

import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.server.ResponseStatusException;
import ras.AguaTarifaAPI.service.exceptions.ExceptionResponse;

import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalAdviceController {
    @ExceptionHandler
    public ResponseEntity<ExceptionResponse> handleNotFound(ChangeSetPersister.NotFoundException exception, WebRequest webRequest) {
        ExceptionResponse response =
                new ExceptionResponse(LocalDateTime.now(),exception.getMessage(), webRequest.getDescription(false));
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ExceptionResponse> handleBadRequest(ResponseStatusException exception, WebRequest webRequest) {
        ExceptionResponse response =
                new ExceptionResponse(LocalDateTime.now(),exception.getMessage(), webRequest.getDescription(false));
        return new ResponseEntity<>(response, exception.getStatusCode());
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ExceptionResponse> handleRunTimeException(RuntimeException ex, WebRequest webRequest) {
        ExceptionResponse response =
                new ExceptionResponse(LocalDateTime.now(),ex.getMessage(), webRequest.getDescription(false));
        return new ResponseEntity<>(response, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ExceptionResponse> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex, WebRequest webRequest) {
        ExceptionResponse response =
                new ExceptionResponse(LocalDateTime.now(),ex.getMessage(), webRequest.getDescription(false));
        return new ResponseEntity<>(response, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionResponse> genericException(Exception ex, WebRequest webRequest) {
        ExceptionResponse response = new ExceptionResponse(LocalDateTime.now(), ex.getMessage(), webRequest.getDescription(false));
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ExceptionResponse> handleIllegalArgumentException(IllegalArgumentException ex, WebRequest webRequest) {
        ExceptionResponse response = new ExceptionResponse(LocalDateTime.now(), ex.getMessage(), webRequest.getDescription(false));
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

}
