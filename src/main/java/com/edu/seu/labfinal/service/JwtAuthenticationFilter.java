package com.edu.seu.labfinal.service;

import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    @Autowired
    private JwtService jwtService;
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
String token="";
        Cookie []cookies=request.getCookies();
        for (var cookie:cookies){
            if (cookie.getName().equals("JWT")){
                token=cookie.getValue();
            }
        }
        if (token.isEmpty()){
            SecurityContextHolder.clearContext();
        }else{


//        String header=request.getHeader("Authentication");
        try {
               String username= jwtService.parseToken(token).getSubject();
               String role= jwtService.getClaims(token);
            SimpleGrantedAuthority authority=new SimpleGrantedAuthority("ROLE_"+role);

            Authentication authentication=new UsernamePasswordAuthenticationToken(username,null, List.of(authority));
            SecurityContextHolder.getContext().setAuthentication(authentication);
        }catch (JwtException e){
            SecurityContextHolder.clearContext();
            e.printStackTrace();
        }

        }
    }
}
