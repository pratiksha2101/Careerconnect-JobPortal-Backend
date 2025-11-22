package com.careerconnect.server.controller;

import com.careerconnect.server.model.User;
import com.careerconnect.server.model.Application;
import com.careerconnect.server.service.SearchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/search")
public class SearchController {

    @Autowired
    private SearchService searchService;

    @GetMapping("/users")
    public List<User> searchUsers(@RequestParam String name) {
        return searchService.searchUsersByName(name);
    }

    @GetMapping("/applications")
    public List<Application> searchApplications(@RequestParam String jobTitle) {
        return searchService.searchApplicationsByJobTitle(jobTitle);
    }
}
