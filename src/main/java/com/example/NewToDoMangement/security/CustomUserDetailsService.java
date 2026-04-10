package com.example.NewToDoMangement.security;

import com.example.NewToDoMangement.Repository.UserRepository;
import com.example.NewToDoMangement.entity.User;
import com.example.NewToDoMangement.exception.ResourceNotFound;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String usernameOrEmail) throws UsernameNotFoundException {

        User user= userRepository.findByUserNameOrEmail(usernameOrEmail,usernameOrEmail).orElseThrow(()->new ResourceNotFound("Username not found"));
        Set<GrantedAuthority> grantedAuthoritySet=user.getUserRoleMapping().
                stream().map((role -> new SimpleGrantedAuthority(role.getRole()))).collect(Collectors.toSet());
        System.out.println(" Custom user details username "+usernameOrEmail);
        System.out.println(" Custom user details user credential "+user.getUserName()+" "+user.getPassword());

        return new org.springframework.security.core.userdetails.User(
                usernameOrEmail,
                user.getPassword(),
                grantedAuthoritySet
        );

    }
}
