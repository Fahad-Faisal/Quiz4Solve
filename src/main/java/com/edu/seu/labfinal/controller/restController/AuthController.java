package com.edu.seu.labfinal.controller.restController;

import com.edu.seu.labfinal.dtos.LoginRequest;
import com.edu.seu.labfinal.dtos.LoginResponse;
import com.edu.seu.labfinal.model.User;
import com.edu.seu.labfinal.repo.UserRepository;
import com.edu.seu.labfinal.service.JwtService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {
    @Autowired
    private UserRepository repository;
    @Autowired
    private JwtService service;

    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody User user) {
        IO.println(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(user));
    }

    @PostMapping("/signin")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest, HttpServletResponse response) {
        User user = repository.findByNameAndPassword(loginRequest.username(), loginRequest.password()).orElseThrow(() -> new IllegalArgumentException("User not found"));
           String accessToken= service.getAccessToken(user);
        if (user != null) {
            Cookie cookie=new Cookie("JWT",accessToken);
            cookie.setPath("/");
            cookie.setHttpOnly(true);
            response.addCookie(cookie);

        }
        assert user != null;
        IO.println(user);
        LoginResponse r=new LoginResponse(user.getName(),accessToken);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(r);
    }
}