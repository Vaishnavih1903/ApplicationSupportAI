package com.SupportSphere.exception;

import com.SupportSphere.response.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EmailAlreadyExistsException.class)
    public ResponseEntity<ApiResponse> handleEmailAlreadyExists(EmailAlreadyExistsException ex){
        ApiResponse response=new ApiResponse(ex.getMessage(),HttpStatus.CONFLICT.value(),LocalDateTime.now());



        return new ResponseEntity<>(response,HttpStatus.CONFLICT);

    }
    @ExceptionHandler(InvalidCredentialException.class)
    public ResponseEntity<ApiResponse> handleInvalidCredentials(InvalidCredentialException ex){
        ApiResponse response=new ApiResponse(
                ex.getMessage(),
                HttpStatus.UNAUTHORIZED.value(),
                LocalDateTime.now()
        );

        return new ResponseEntity<>(response,HttpStatus.UNAUTHORIZED);

    }
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ApiResponse> handleUserNotFoundException(UserNotFoundException ex){
        ApiResponse response=new ApiResponse(ex.getMessage(),HttpStatus.NOT_FOUND.value(), LocalDateTime.now());
        return new ResponseEntity<>(response,HttpStatus.NOT_FOUND);
    }


}
