package com.careerconnect.server.controller;

import com.careerconnect.server.model.ApplicationStatus;
import com.careerconnect.server.service.ApplicationStatusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/statuses")
public class ApplicationStatusController {

    @Autowired
    private ApplicationStatusService statusService;

    @GetMapping
    public List<ApplicationStatus> getAllStatus() {
        return statusService.getAllStatus();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApplicationStatus> getStatusById(@PathVariable Long id) {
        return statusService.getStatusById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ApplicationStatus createStatus(@RequestBody ApplicationStatus status) {
        return statusService.createStatus(status);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApplicationStatus> updateStatus(@PathVariable Long id, @RequestBody ApplicationStatus statusDetails) {
        ApplicationStatus updated = statusService.updateStatus(id, statusDetails);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStatus(@PathVariable Long id) {
        statusService.deleteStatus(id);
        return ResponseEntity.noContent().build();
    }
}

