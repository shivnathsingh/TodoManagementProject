package com.example.NewToDoMangement.utills;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

public class PasswordEncoderImpl {


    public  static  void main(String areg[])
    {
        PasswordEncoder passwordEncoder=new BCryptPasswordEncoder();
        System.out.println(" password "+passwordEncoder.encode("password"));
        System.out.println(" admin "+passwordEncoder.encode("admin"));


    }



}
