package com.example.NewToDoMangement.exception;

public class AuthApiException extends RuntimeException{
    String msg;

    public AuthApiException(String msg) {
        super(msg);
    }
}
