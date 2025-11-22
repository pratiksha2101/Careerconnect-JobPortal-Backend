package com.careerconnect.server.service;

import com.careerconnect.server.model.User;
import com.careerconnect.server.repository.UserRepository;
import com.careerconnect.server.security.JwtUtil;
import com.careerconnect.server.security.CustomUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private CustomUserDetailsService userDetailsService;

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public User createUser(User user) {
        user.setPassword(encoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    public User updateUser(Long id, User userDetails) {
        return userRepository.findById(id).map(user -> {
            user.setName(userDetails.getName());
            user.setEmail(userDetails.getEmail());
            if (userDetails.getPassword() != null && !userDetails.getPassword().isEmpty()) {
                user.setPassword(encoder.encode(userDetails.getPassword()));
            }
            user.setRoles(userDetails.getRoles());
            user.setBio(userDetails.getBio());
            user.setSkills(userDetails.getSkills());
            user.setResumeUrl(userDetails.getResumeUrl());
            user.setProfilePictureUrl(userDetails.getProfilePictureUrl());
            user.setExperienceSummary(userDetails.getExperienceSummary());
            return userRepository.save(user);
        }).orElse(null);
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    public String loginAndGetToken(String email, String rawPassword) {
        Optional<User> uopt = userRepository.findByEmail(email);
        if (uopt.isEmpty()) return null;
        User u = uopt.get();
        if (encoder.matches(rawPassword, u.getPassword())) {
            UserDetails ud = userDetailsService.loadUserByUsername(u.getEmail());
            return jwtUtil.generateToken(ud);
        }
        return null;
    }
}
