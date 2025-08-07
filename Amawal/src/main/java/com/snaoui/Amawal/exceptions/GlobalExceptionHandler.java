package com.snaoui.Amawal.exceptions;

import jakarta.persistence.EntityNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import javax.naming.OperationNotSupportedException;
import java.util.Map;
import java.util.NoSuchElementException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger LOGGER = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(ObjectValidationException.class)
    public ResponseEntity<?> HandleObjectValidationException(ObjectValidationException e) {
        ExceptionRepresentation representation = ExceptionRepresentation.builder()
                .errorMessage("Object validation error has occurred")
                .errorSource(e.getMessage())
                .validationErrors(e.getViolations())
                .build();
        LOGGER.error(e.getViolations().toString());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(representation);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<?> HandleDataIntegrityException(DataIntegrityViolationException e) {
        ExceptionRepresentation representation = ExceptionRepresentation.builder()
                .errorMessage("Data Integrity error has occurred")
                .errorSource(e.getMessage())
                .build();
        LOGGER.error(e.getMessage());

        return new ResponseEntity<>(representation, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<?> HandleEntityNotFoundException(EntityNotFoundException e) {
        ExceptionRepresentation representation = ExceptionRepresentation.builder()
                .errorMessage("Object not found error has occurred")
                .errorSource(e.getMessage())
                .build();
        LOGGER.error(e.getMessage());
        return new ResponseEntity<>(representation, HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<?> HandleNoSuchElementException(NoSuchElementException e) {
        ExceptionRepresentation representation = ExceptionRepresentation.builder()
                .errorMessage("Object not found error has occurred")
                .errorSource(e.getMessage())
                .build();
        LOGGER.error(e.getMessage());
        return new ResponseEntity<>(representation, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(DisabledException.class)
    public ResponseEntity<?> HandleDisabledUserException(DisabledException e) {
        ExceptionRepresentation representation = ExceptionRepresentation.builder()
                .errorMessage("Your account is not yet activated")
                .errorSource(e.getMessage())
                .build();
        LOGGER.error(e.getMessage());
        return new ResponseEntity<>(representation, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<?> HandleDisabledUserException(BadCredentialsException e) {
        ExceptionRepresentation representation = ExceptionRepresentation.builder()
                .errorMessage("Your password is not correct")
                .errorSource(e.getMessage())
                .build();
        LOGGER.error(e.getMessage());
        return new ResponseEntity<>(representation, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(OperationNotSupportedException.class)
    public ResponseEntity<?> HandleOperationNotAllowedException(OperationNotSupportedException e) {
        ExceptionRepresentation representation = ExceptionRepresentation.builder()
                .errorMessage("Operation not allowed error has occurred")
                .errorSource(e.getMessage())
                .build();
        LOGGER.error(e.getMessage());
        return new ResponseEntity<>(representation, HttpStatus.METHOD_NOT_ALLOWED);
    }

    @ExceptionHandler(MyCustomException.class)
    public ResponseEntity<?> handleMyCustomException(MyCustomException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("error", e.getMessage()));
    }

    @ExceptionHandler(Exception.class) // fallback for anything else
    public ResponseEntity<?> handleAll(Exception e) {
        e.printStackTrace(); // helpful for debugging
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("error", e.getMessage()));
    }

}
