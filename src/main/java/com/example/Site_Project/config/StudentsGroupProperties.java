package com.example.Site_Project.config;

import com.example.Site_Project.model.StudentContent;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
@Configuration
@ConfigurationProperties(prefix = "initializer")
public class StudentsGroupProperties {
    private List<StudentContent> studentGroupConfigList;

    private Long id;
    private String fio;
    private LocalDate dateOfBirth;
    private Integer age;
    private String work;

    public StudentsGroupProperties() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFio() {
        return fio;
    }

    public void setFio(String fio) {
        this.fio = fio;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getWork() {
        return work;
    }

    public void setWork(String work) {
        this.work = work;
    }

    public List<StudentContent> getStudentGroupConfigList() {
        return studentGroupConfigList;
    }

    public void setStudentGroupConfigList(List<StudentContent> studentGroupConfigList) {
        this.studentGroupConfigList = studentGroupConfigList;
    }
}
