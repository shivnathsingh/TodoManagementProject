package com.example.NewToDoMangement.config;

import com.example.NewToDoMangement.security.JwtAuthenticationEntryPoint;
import com.example.NewToDoMangement.security.JwtAuthenticationFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
//import org.springframework.security.authentication.AuthenticationManagerBuilder;


@Configuration
@EnableMethodSecurity   // This is used to enable method level authorization

public class SpringSecurityConfig {

    // Inject UserDetailsService for database authentication
    UserDetailsService userDetailsService;

    private JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;

    private JwtAuthenticationFilter jwtAuthenticationFilter;



    public SpringSecurityConfig(UserDetailsService userDetailsService, JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint, JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.userDetailsService = userDetailsService;
        this.jwtAuthenticationEntryPoint = jwtAuthenticationEntryPoint;
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }




    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {

        httpSecurity.csrf().disable().authorizeHttpRequests(
                (authorize)->{

                    /*
                    Below code is for Role based authorization

                   authorize.requestMatchers(HttpMethod.POST,"/todo/**").hasRole("ADMIN");
                   authorize.requestMatchers(HttpMethod.PUT,"/todo/**").hasRole("ADMIN");
                   authorize.requestMatchers(HttpMethod.DELETE,"/todo/**").hasRole("ADMIN");
                   authorize.requestMatchers(HttpMethod.PATCH,"/todo/**").hasAnyRole("ADMIN","USER");
//This is will permit all user to access get method publicly without any credentials
                   authorize.requestMatchers(HttpMethod.GET,"/todo/**").permitAll();

                     */
                    authorize.requestMatchers(HttpMethod.POST,"/auth/api/**").permitAll();
                   authorize.anyRequest().authenticated();
                }).httpBasic(Customizer.withDefaults());


       // Below 2 lines to configure JWT in Spring security
        httpSecurity.exceptionHandling(exception->exception.authenticationEntryPoint(jwtAuthenticationEntryPoint));
        httpSecurity.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
        return httpSecurity.build();
    }


    @Bean
    PasswordEncoder passwordEncoder()
    {
        return new BCryptPasswordEncoder();
    }

 // DataBase based Authentication

 @Bean
 public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
     return configuration.getAuthenticationManager();
 }




//InMemory Based Authentication now comenting because using database authentication

//    @Bean
//    public UserDetailsService userDetailsService()
//    {
//        UserDetails shivnath= User.builder().
//                username("shivnath").
//                password(passwordEncoder().encode("password")).
//                roles("USER").build();
//
//        UserDetails admin=User.builder().
//                username("admin").
//                password(passwordEncoder().encode("admin")).
//                roles("ADMIN")
//                .build();
//
//        return new InMemoryUserDetailsManager(shivnath,admin);
//    }


}

