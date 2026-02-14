package com.example.Site_Project.model;

import java.time.LocalDate;
import java.util.Date;

public class StudentContent {

    private static Long NEXT_ID = 0L;

    private Long id;
    private String fio;
    private LocalDate dateOfBirth;
    private Integer years;
    private String work;

    public StudentContent() {
    }

    public StudentContent(String fio, LocalDate dateOfBirth, Integer years, String work) {
        this.id = ++NEXT_ID;
        this.fio = fio;
        this.dateOfBirth = dateOfBirth;
        this.years = years;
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

    public Integer getYears() {
        return years;
    }

    public void setYears(Integer years) {
        this.years = years;
    }

    public String getWork() {
        return work;
    }

    public void setWork(String work) {
        this.work = work;
    }
}
