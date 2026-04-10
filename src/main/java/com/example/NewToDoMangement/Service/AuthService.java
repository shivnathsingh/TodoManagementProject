package com.example.NewToDoMangement.Service;

import com.example.NewToDoMangement.dto.LoginDto;
import com.example.NewToDoMangement.dto.RegisterDto;

public interface AuthService {

    String register(RegisterDto registerDto);
    String login(LoginDto loginDto);

}
