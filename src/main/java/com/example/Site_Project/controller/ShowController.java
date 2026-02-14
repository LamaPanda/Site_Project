package com.example.Site_Project.controller;

import com.example.Site_Project.model.PageContent;
import com.example.Site_Project.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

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

    @PostMapping(path = "/form-update", consumes = {MediaType.APPLICATION_FORM_URLENCODED_VALUE})
    public String updateFormContent(PageContent content) {
        service.updateContent(content);
        return "redirect:/";
    }


}
