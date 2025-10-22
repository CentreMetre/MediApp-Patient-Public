package com.mediapp.mediappstaff.exception;

import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler
{
    Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<String> handleEntityNotFoundException(EntityNotFoundException e)
    {
        logger.info("Entity not found: {}", e.getMessage());
        return ResponseEntity.status(404).body(e.getMessage());
    }

    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<String> handleIllegalStateException(IllegalStateException e)
    {
        logger.warn("Illegal state: {}", e.getMessage());
        return ResponseEntity.status(400).body(e.getMessage());
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleIllegalArgumentException(IllegalArgumentException e)
    {
        logger.warn("Illegal argument: {}", e.getMessage());
        return ResponseEntity.status(400).body(e.getMessage());
    }

    /**
     * Handles {@link EntityExistsException} which is thrown when attempting to create and entity that
     * already exists. E.g. if a patient is attempted to be written with an already existing NHS number.
     * @param e The thrown {@code EntityExistsException}
     * @return A {@code ResponseEntity} entity with a "409 Conflict" status code and the message of the exception to the client
     */
    @ExceptionHandler(EntityExistsException.class)
    public ResponseEntity<String> handleEntityExistsException(EntityExistsException e)
    {
        logger.warn("Entity already exists: {}", e.getMessage());
        return ResponseEntity.status(409).body(e.getMessage());
    }

    @ExceptionHandler(UsernameNotFoundException.class)
    public ResponseEntity<String> handleUsernameNotFoundException(UsernameNotFoundException e)
    {
        logger.info("StaffID not found: {}", e.getMessage());
        return ResponseEntity.status(401).body(e.getMessage());
    }
}
