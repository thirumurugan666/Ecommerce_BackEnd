package com.ecommerce.ecombackend.configuration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.ecommerce.ecombackend.service.LoginService;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {
    @Autowired 
    private LoginService login_service;
    @Autowired
    private JwtFilter jwtFilter;
   @Bean
   public SecurityFilterChain securityFilterChain(HttpSecurity http)
   {
    
       http.authorizeHttpRequests(req -> req
    .requestMatchers(
        "/user/add",
        "/user/login",
        "/admin/add",
        "/admin/login"
    ).permitAll()

    .requestMatchers("/user/**", "/order/**", "/cart/**", "/payment/**")
    .hasRole("USER")

    .requestMatchers("/admin/**", "/product/**")
    .hasRole("ADMIN")

    .anyRequest().authenticated()
      
);
       http.formLogin(form->form.disable());
       http.csrf(csrf->csrf.disable());
       http.addFilterBefore(jwtFilter , UsernamePasswordAuthenticationFilter.class );
       http.sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
       return http.build();

   }
   @Bean
   public AuthenticationProvider authenticationProvider()
   {
       DaoAuthenticationProvider daoprovider = new DaoAuthenticationProvider(login_service);
       daoprovider.setPasswordEncoder(new BCryptPasswordEncoder());
       return daoprovider;
   }
   @Bean
   public AuthenticationManager authenticationManager(AuthenticationConfiguration config)
   {
    return config.getAuthenticationManager();
   }
}
