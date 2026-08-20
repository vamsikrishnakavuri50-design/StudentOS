package com.studentos.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(
	        UserNotFoundException.class)
	public ResponseEntity<Map<String,String>>
	handleUserNotFound(
	        UserNotFoundException ex) {

	    Map<String,String> response =
	            new HashMap<>();

	    response.put(
	            "message",
	            ex.getMessage());

	    return new ResponseEntity<>(
	            response,
	            HttpStatus.NOT_FOUND);
	}

    @ExceptionHandler(
            MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>>
    handleValidation(
            MethodArgumentNotValidException ex){

        Map<String,String> errors =
                new HashMap<>();

        ex.getBindingResult()
                .getFieldErrors()
                .forEach(error ->
                        errors.put(
                                error.getField(),
                                error.getDefaultMessage()));

        return new ResponseEntity<>(
                errors,
                HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(
            EmailAlreadyExistsException.class)
    public ResponseEntity<Map<String,String>>
    handleEmailException(
            EmailAlreadyExistsException ex){

        Map<String,String> map =
                new HashMap<>();

        map.put(
                "message",
                ex.getMessage());

        return ResponseEntity
                .badRequest()
                .body(map);
    }
    
    @ExceptionHandler(
            InvalidPasswordException.class)
    public ResponseEntity<Map<String,String>>
    handlePasswordException(
            InvalidPasswordException ex){

        Map<String,String> map =
                new HashMap<>();

        map.put(
                "message",
                ex.getMessage());

        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(map);
    }
}