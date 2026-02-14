package com.example.Site_Project.service;

import com.example.Site_Project.model.PageContent;
import org.springframework.stereotype.Service;

@Service
public class ProjectService {
    private final PageContent content = new PageContent("Zinkin A. A.", "21-POz", "NGTU", "Dopustim");

    public PageContent getContent() {
        return content;
    }

    public void updateContent(PageContent newContent) {
        content.setAuthor(newContent.getAuthor());
        content.setGroup(newContent.getGroup());
        content.setUniversity(newContent.getUniversity());
        content.setDescription(newContent.getDescription());
    }
}
