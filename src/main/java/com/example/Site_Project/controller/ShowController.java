package com.example.Site_Project.controller;

import com.example.Site_Project.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ShowController {

    private final ProjectService service;

    @Autowired
    public ShowController(ProjectService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String getPage(Model model){
        var content = service.getContent();
        model.addAttribute("author", service.getContent().getAuthor());
        model.addAttribute("group", service.getContent().getGroup());
        model.addAttribute("university", service.getContent().getUniversity());
        model.addAttribute("description", service.getContent().getDescription());
        return "hw";
    }

    @GetMapping("/updated")
    public String getUpdatedPage(Model model){
        model.addAttribute("author", service.getContent().getAuthor());
        model.addAttribute("group", service.getContent().getGroup());
        model.addAttribute("university", service.getContent().getUniversity());
        model.addAttribute("description", service.getContent().getDescription());
        return "updatePage";
    }


}
