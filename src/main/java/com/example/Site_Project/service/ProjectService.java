package com.example.Site_Project.service;

import com.example.Site_Project.model.PageContent;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProjectService {
    private PageContent content = new PageContent("Zinkin A. A.", "21-POz", "NGTU", "Dopustim");

    public PageContent getContent() {
        return content;
    }

    public void updateContent(PageContent newContent){
        content = newContent;
    }
}
