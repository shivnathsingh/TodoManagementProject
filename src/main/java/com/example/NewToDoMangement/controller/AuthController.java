package com.example.NewToDoMangement.controller;


import com.example.NewToDoMangement.Service.AuthService;
import com.example.NewToDoMangement.dto.JwtAuthResponse;
import com.example.NewToDoMangement.dto.LoginDto;
import com.example.NewToDoMangement.dto.RegisterDto;
import lombok.extern.java.Log;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/auth/api")

public class AuthController {

    AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("register")
    public ResponseEntity<String> register(@RequestBody RegisterDto registerDto)
    {
        authService.register(registerDto);
        HttpHeaders headers=new HttpHeaders();
        ArrayList<String> list=new ArrayList<>();
        list.add("User registered with userName "+registerDto.userName()+" emailId "+registerDto.email());
        headers.add("User Details ", String.valueOf(list));
        return new ResponseEntity<>("User Registerd Successfully",headers, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<JwtAuthResponse> login(@RequestBody LoginDto loginDto)
    {
        String token=authService.login(loginDto);
       JwtAuthResponse jwtAuthResponse=new JwtAuthResponse();
       jwtAuthResponse.setAccessToekn(token);
       System.out.println(" token in contriller "+token);
       return new ResponseEntity<>(jwtAuthResponse,HttpStatus.OK);
    }


}
