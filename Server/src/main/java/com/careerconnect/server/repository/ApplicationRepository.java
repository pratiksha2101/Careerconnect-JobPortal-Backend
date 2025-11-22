package com.careerconnect.server.repository;

import com.careerconnect.server.model.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application, Long> {

    List<Application> findByJobTitleContainingIgnoreCase(String jobTitle);
}
