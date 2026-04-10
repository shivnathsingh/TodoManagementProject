package com.example.NewToDoMangement.dto;

public record LoginDto(
        String usernameOrEmail,
        String password
) {
}
