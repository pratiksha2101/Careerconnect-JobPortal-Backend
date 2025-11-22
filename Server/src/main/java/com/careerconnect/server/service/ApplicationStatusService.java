package com.careerconnect.server.service;

import com.careerconnect.server.model.ApplicationStatus;
import com.careerconnect.server.repository.ApplicationStatusRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ApplicationStatusService {

    @Autowired
    private ApplicationStatusRepository statusRepository;

    public List<ApplicationStatus> getAllStatus() {
        return statusRepository.findAll();
    }

    public Optional<ApplicationStatus> getStatusById(Long id) {
        return statusRepository.findById(id);
    }

    public ApplicationStatus createStatus(ApplicationStatus status) {
        return statusRepository.save(status);
    }

    public ApplicationStatus updateStatus(Long id, ApplicationStatus statusDetails) {
        return statusRepository.findById(id).map(status -> {
            status.setName(statusDetails.getName());
            status.setDescription(statusDetails.getDescription());
            return statusRepository.save(status);
        }).orElse(null);
    }

    public void deleteStatus(Long id) {
        statusRepository.deleteById(id);
    }
}
