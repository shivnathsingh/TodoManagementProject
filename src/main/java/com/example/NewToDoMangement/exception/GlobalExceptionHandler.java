package com.example.NewToDoMangement.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFound.class)
    public ResponseEntity<ErrorDetails> resouseceNotFound(ResourceNotFound resourceNotFound, HttpServletRequest request)
    {
        ErrorDetails errorDetails=new ErrorDetails(
                resourceNotFound.getMessage(),
                HttpStatus.NOT_FOUND+"",
                request.getRequestURI(),
                request.getHeader("X-Correlation-Id"),
                LocalDateTime.now()
        );
        resourceNotFound.printStackTrace();
        return new ResponseEntity<>(errorDetails,HttpStatus.NOT_FOUND);
    }

    // Auth Api Exception handler

    @ExceptionHandler(AuthApiException.class)
    public ResponseEntity<ErrorDetails> userAlreadyExist(AuthApiException e,HttpServletRequest httpServletRequest)
    {
        ErrorDetails errorDetails=new ErrorDetails(
                e.getMessage(),
                HttpStatus.BAD_REQUEST.toString(),
                httpServletRequest.getRequestURI(),
                httpServletRequest.getHeader("X-Correlation-Id"),
                LocalDateTime.now()
        );
        HttpHeaders headers=new HttpHeaders();
        headers.add("Error Code ",HttpStatus.BAD_REQUEST.toString());
        return new ResponseEntity<>(errorDetails,headers,HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<ErrorDetails> genericException(Exception e, WebRequest request)
    {
        ErrorDetails errorDetails =new ErrorDetails(
                e.getMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR.toString(),
                request.getDescription(false),
                request.getHeader("X-Correlation-Id"),
                LocalDateTime.now()
        );
        e.printStackTrace();
        return new ResponseEntity<>(errorDetails,HttpStatus.INTERNAL_SERVER_ERROR);
    }


}
