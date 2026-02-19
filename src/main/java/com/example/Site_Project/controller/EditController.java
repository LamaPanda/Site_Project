package com.example.Site_Project.controller;

import com.example.Site_Project.model.MainPageContent;
import com.example.Site_Project.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EditController {
    private final ProjectService service;

    @Autowired
    public EditController(ProjectService service) {
        this.service = service;
    }

    @PostMapping(path = "/update")
    public boolean updateContent(@RequestBody MainPageContent content) {
        service.updateMainContent(content);
        return true;
    }
}
