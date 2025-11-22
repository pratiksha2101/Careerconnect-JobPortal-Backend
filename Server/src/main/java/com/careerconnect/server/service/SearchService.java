package com.careerconnect.server.service;

import com.careerconnect.server.model.User;
import com.careerconnect.server.model.Application;
import com.careerconnect.server.repository.UserRepository;
import com.careerconnect.server.repository.ApplicationRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SearchService {

    private final UserRepository userRepository;
    private final ApplicationRepository applicationRepository;

    public SearchService(UserRepository userRepository, ApplicationRepository applicationRepository) {
        this.userRepository = userRepository;
        this.applicationRepository = applicationRepository;
    }

    public List<User> searchUsersByName(String name) {
        return userRepository.findByNameContainingIgnoreCase(name);
    }

    public List<Application> searchApplicationsByJobTitle(String jobTitle) {
        return applicationRepository.findByJobTitleContainingIgnoreCase(jobTitle);
    }
}
