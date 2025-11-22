package com.careerconnect.server.controller;

import com.careerconnect.server.dto.LoginRequest;
import com.careerconnect.server.dto.LoginResponse;
import com.careerconnect.server.dto.UserDto;
import com.careerconnect.server.model.User;
import com.careerconnect.server.repository.UserRepository;
import com.careerconnect.server.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/users")
@CrossOrigin("*")
public class UserController {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private UserService userService;

    // REGISTER USER
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody UserDto userDto) {
        Optional<User> existingUser = userRepo.findByEmail(userDto.getEmail());
        if (existingUser.isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("Email already registered!");
        }

        User user = new User();
        user.setName(userDto.getName());
        user.setEmail(userDto.getEmail());
        user.setPassword(userDto.getPassword());
        user.setRoles(userDto.getRoles());
        user.setBio(userDto.getBio());
        user.setSkills(userDto.getSkills());
        user.setResumeUrl(userDto.getResumeUrl());
        user.setProfilePictureUrl(userDto.getProfilePictureUrl());
        user.setExperienceSummary(userDto.getExperienceSummary());

        userService.createUser(user);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body("User registered successfully!");
    }

    // LOGIN USER
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        String token = userService.loginAndGetToken(loginRequest.getEmail(), loginRequest.getPassword());
        if (token == null) {
            return ResponseEntity.status(401).body("Invalid email or password");
        }
        return ResponseEntity.ok(new LoginResponse(token));
    }

    // GET LOGGED-IN USER DETAILS
    @GetMapping("/me")
    public ResponseEntity<?> getMyDetails(Authentication auth) {
        if (auth == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("User not authenticated!");
        }

        Optional<User> userOpt = userRepo.findByEmail(auth.getName());
        if (userOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("User not found!");
        }

        return ResponseEntity.ok(userOpt.get());
    }
}

