package com.example.NewToDoMangement.Service.ServiceImpl;

import com.example.NewToDoMangement.Repository.UserRepository;
import com.example.NewToDoMangement.Service.AuthService;
import com.example.NewToDoMangement.dto.LoginDto;
import com.example.NewToDoMangement.dto.RegisterDto;
import com.example.NewToDoMangement.entity.User;
import com.example.NewToDoMangement.exception.AuthApiException;
import com.example.NewToDoMangement.exception.ResourceNotFound;
import com.example.NewToDoMangement.security.JwtTokenProvider;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
public class AuthServiceImpl implements AuthService {

    UserRepository userRepository;
    PasswordEncoder passwordEncoder;

    // To enable Jwt token

    JwtTokenProvider jwtTokenProvider;

    //for login service
    AuthenticationManager authenticationManager;

    public AuthServiceImpl(JwtTokenProvider j,UserRepository userRepository, PasswordEncoder passwordEncoder,AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager=authenticationManager;
        this.jwtTokenProvider=j;
    }

    @Override
    public String register(RegisterDto registerDto) {

        if(userRepository.existsByUserName(registerDto.userName()))
        {
            throw new AuthApiException(" UserName already exist");
        }
        if(userRepository.existsByEmail(registerDto.email()))
        {
            throw new AuthApiException(" EmailId already exist");
        }

        User user=new User();
        user.setName(registerDto.name());
        user.setUserName(registerDto.userName());
        user.setEmail(registerDto.email());
        user.setMobile(registerDto.mobile());
        user.setPassword(passwordEncoder.encode(registerDto.password()));
        userRepository.save(user);
        System.out.println("User Registered Successfully");
        return "User Registered Successfully";
    }

    @Override
    public String login(LoginDto loginDto) {

       Authentication a=authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                        loginDto.usernameOrEmail(),
                        loginDto.password()));
        SecurityContextHolder.getContext().setAuthentication(a);
        String token=jwtTokenProvider.generateToken(a);


        return token;
    }


}
