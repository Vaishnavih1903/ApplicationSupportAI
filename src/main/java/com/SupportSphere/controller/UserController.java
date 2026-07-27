package com.SupportSphere.controller;

import com.SupportSphere.dto.LoginRequest;
import com.SupportSphere.dto.RegisterRequest;
import com.SupportSphere.response.ApiResponse;
import com.SupportSphere.response.LoginResponse;
import com.SupportSphere.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    private final UserService userService;
    public UserController(UserService userService){
        this.userService=userService;
    }
    @PostMapping("/register")
    public ResponseEntity<ApiResponse> register(@Valid @RequestBody RegisterRequest registerRequest){
        userService.registerUser(registerRequest);
        ApiResponse response=new ApiResponse("User Registerd Successfully", HttpStatus.CREATED.value(), LocalDateTime.now());
        return new ResponseEntity<>(response,HttpStatus.CREATED);
    }
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest loginRequest){

        LoginResponse response=userService.loginUser(loginRequest);
        return ResponseEntity.ok(response);
    }
}
