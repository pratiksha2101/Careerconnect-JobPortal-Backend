package com.careerconnect.server.service;

import com.careerconnect.server.model.Application;
import com.careerconnect.server.repository.ApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ApplicationService {

    @Autowired
    private ApplicationRepository applicationRepository;

    public List<Application> getAllApplications() {
        return applicationRepository.findAll();
    }

    public Optional<Application> getApplicationById(Long id) {
        return applicationRepository.findById(id);
    }

    public Application createApplication(Application application) {
        return applicationRepository.save(application);
    }

    public Application updateApplication(Long id, Application applicationDetails) {
        return applicationRepository.findById(id).map(application -> {
            application.setJobTitle(applicationDetails.getJobTitle());
            application.setDescription(applicationDetails.getDescription());
            application.setStatus(applicationDetails.getStatus());
            application.setApplicant(applicationDetails.getApplicant());
            return applicationRepository.save(application);
        }).orElse(null);
    }

    public void deleteApplication(Long id) {
        applicationRepository.deleteById(id);
    }
}
