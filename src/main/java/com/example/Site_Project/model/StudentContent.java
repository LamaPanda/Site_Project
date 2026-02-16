package com.example.Site_Project.model;

import java.time.LocalDate;

public class StudentContent {

    private static Long NEXT_ID = 0L;

    private Long id;
    private String fio;
    private LocalDate dateOfBirth;
    private Integer age;
    private String work;

    public StudentContent() {
    }

    public StudentContent(String fio, LocalDate dateOfBirth, Integer years, String work) {
        this.id = ++NEXT_ID;
        this.fio = fio;
        this.dateOfBirth = dateOfBirth;
        this.age = years;
        this.work = work;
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
}
