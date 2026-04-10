package com.example.NewToDoMangement.dto;

public record RegisterDto(
        String name,
        String userName,
        String email,
        String mobile,
        String password
) {
}
