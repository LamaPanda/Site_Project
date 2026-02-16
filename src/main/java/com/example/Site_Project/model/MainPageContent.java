package com.example.Site_Project.model;

public class MainPageContent {
    private String author;
    private String group;
    private String university;
    private String description;

    public MainPageContent() {
    }

    public MainPageContent(String author, String group, String university, String description) {
        this.author = author;
        this.group = group;
        this.university = university;
        this.description = description;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getGroup() {
        return group;
    }

    public void setGroup(String group) {
        this.group = group;
    }

    public String getUniversity() {
        return university;
    }

    public void setUniversity(String university) {
        this.university = university;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
