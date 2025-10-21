package com.spring.ecommerce.config;

import com.spring.ecommerce.service.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtFilter extends OncePerRequestFilter {

    @Autowired
    private UserDetailsService userDetailsService;
    @Autowired
    private JwtService jwtService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        // Permit login and register endpoints
        String path = request.getRequestURI();
        if(path.contains("/login") || path.contains("/register")){
            filterChain.doFilter(request,response);
            return;
        }
        // Set token and username to null
        String token = null;
        String userName = null;

        String authHeader = request.getHeader("Authorization");

        // Extract token and username from authHeader
        if(authHeader != null && authHeader.startsWith("Bearer ")){
            token = authHeader.substring(7);
            userName = jwtService.extractUserName(token);
        }
        else{
            throw new ServletException("Bearer Token is invalid");
        }

        // Check if username is not null and authentication, an object is not set in security context holder
        if(userName != null && SecurityContextHolder.getContext().getAuthentication() == null){
            // Validate JWT Token Authenticity
            UserDetails userDetails = userDetailsService.loadUserByUsername(userName);
            if(jwtService.validate(token, userDetails)){
                UsernamePasswordAuthenticationToken authentication = new
                        UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
            else{
                throw new ServletException("Invalid Token");
            }
        }
        filterChain.doFilter(request, response);
    }
}
