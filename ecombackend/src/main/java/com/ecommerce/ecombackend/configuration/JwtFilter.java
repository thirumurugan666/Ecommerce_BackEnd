package com.ecommerce.ecombackend.configuration;

import java.io.IOException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.ecommerce.ecombackend.service.JwtToken;
import com.ecommerce.ecombackend.service.LoginService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter {
   @Autowired
   private JwtToken jwt_token;
   @Autowired
   LoginService login_service;
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
          String auth_header = request.getHeader("Authorization");
          String token = null;
          String useremail =  null;
         if(auth_header!=null && auth_header.startsWith("Bearer"))
         {
          token = auth_header.substring(7);
          useremail = jwt_token.getUserEmail(token);
         }
         if(useremail!=null && SecurityContextHolder.getContext().getAuthentication()==null)
         {
            UserDetails user = login_service.loadUserByUsername(useremail);
            if(jwt_token.ValidateToken(token,user))
            {
                UsernamePasswordAuthenticationToken validatetoken = new UsernamePasswordAuthenticationToken(user ,null, user.getAuthorities());
                SecurityContextHolder.getContext().setAuthentication(validatetoken);
            }
         }
         filterChain.doFilter(request, response);

    }
}
