package com.example.Site_Project.controller;

import com.example.Site_Project.model.MainPageContent;
import com.example.Site_Project.model.StudentContent;
import com.example.Site_Project.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ShowController {

    private final ProjectService service;

    @Autowired
    public ShowController(ProjectService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String getPage(Model model){
        var content = service.getMainPageContent();
        model.addAttribute("author", service.getMainPageContent().getAuthor());
        model.addAttribute("group", service.getMainPageContent().getGroup());
        model.addAttribute("university", service.getMainPageContent().getUniversity());
        model.addAttribute("description", service.getMainPageContent().getDescription());
        return "main";
    }

    @GetMapping("/updated")
    public String getUpdatedPage(Model model){
        model.addAttribute("author", service.getMainPageContent().getAuthor());
        model.addAttribute("group", service.getMainPageContent().getGroup());
        model.addAttribute("university", service.getMainPageContent().getUniversity());
        model.addAttribute("description", service.getMainPageContent().getDescription());
        return "update-page";
    }

    @PostMapping(path = "/form-update", consumes = {MediaType.APPLICATION_FORM_URLENCODED_VALUE})
    public String updateFormContent(MainPageContent content) {
        service.updateMainContent(content);
        return "redirect:/";
    }

    @GetMapping("/students-group")
    public String getStudentsPage(Model model){
        var students = service.getStudentsContent();
        model.addAttribute("students", students);
        return "student-group";
    }

    @PostMapping("/students-group/delete-all")
    public String deleteStudentsContent(){
        service.deleteContentPage();
        return "redirect:/students-group";
    }

    @GetMapping("/student-by-id/{id}")
    public String getStudentByIdPage(Model model, @PathVariable Long id){
        var student = service.getStudentContentById(id);
        model.addAttribute("student",student);
        return "student-by-id";
    }

    @GetMapping("/student-by-id/update/{id}")
    public String updateStudentInfo(Model model, @PathVariable Long id){
        var student = service.getStudentContentById(id);
        model.addAttribute("student",student);
        return "update-student";
    }

    @PostMapping("/student-by-id/delete")
    public String deleteStudentInfo(@RequestParam Long id){
        service.deleteStudentById(id);
        return "redirect:/students-group";
    }

    @PostMapping("/student-by-id/update/{id}")
    public String updateStudent(@PathVariable Long id, StudentContent newStudentContent){
        service.updateStudentById(id,newStudentContent);
        return String.format("redirect:/student-by-id/%s",id);
    }

    @GetMapping("/add-student")
    public String getAddStudentPage(){
        return "add-student";
    }

    @PostMapping("/add-student")
    public String addStudentContent(StudentContent student){
        service.addStudentContent(student);
        return "redirect:/students-group";
    }
}
