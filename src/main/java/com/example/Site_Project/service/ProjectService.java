package com.example.Site_Project.service;

import com.example.Site_Project.config.MainPageInfoProperties;
import com.example.Site_Project.config.StudentsGroupProperties;
import com.example.Site_Project.model.MainPageContent;
import com.example.Site_Project.model.StudentContent;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProjectService {
    private final com.example.Site_Project.model.MainPageContent MainPageContent = new MainPageContent();
    private final List<StudentContent> studentsInfo = new ArrayList<>();
    private final MainPageInfoProperties mainPageProperties;
    private final StudentsGroupProperties studentsGroupProperties;


    @Autowired
    public ProjectService(MainPageInfoProperties mainPageProperties, StudentsGroupProperties studentsGroupProperties) {
        this.mainPageProperties = mainPageProperties;
        this.studentsGroupProperties = studentsGroupProperties;
    }

    @PostConstruct
    public void init() {
        MainPageContent.setAuthor(mainPageProperties.getAuthor());
        MainPageContent.setGroup(mainPageProperties.getGroup());
        MainPageContent.setUniversity(mainPageProperties.getUniversity());
        MainPageContent.setDescription(mainPageProperties.getDescription());

        List<StudentContent> configGroupList = studentsGroupProperties.getStudentGroupConfigList();

        for (StudentContent student : configGroupList) {
            addStudentContent(student);
        }
//        for (var i = 0; i <= configGroupList.size(); i++) {
//            studentsInfo.add(new StudentContent(
//                    studentsGroupProperties.getFio(),
//                    studentsGroupProperties.getDateOfBirth(),
//                    studentsGroupProperties.getAge(),
//                    studentsGroupProperties.getWork()));
//        }
        studentsInfo.addAll(
                List.of(
                        new StudentContent(
                                "Зинкин Алексей Алексеевич",
                                LocalDate.of(2006, 5, 7),
                                19,
                                "None"
                        ),
                        new StudentContent(
                                "Зинкин Дмитрий Александрович",
                                LocalDate.now(),
                                26,
                                "None"
                        ),
                        new StudentContent(
                                "Карпов Дмитрий Алексеевич",
                                LocalDate.now(),
                                21,
                                "None"
                        )
                )
        );
    }

    /**
     * Получение информации о проекте на главной странице
     */
    public com.example.Site_Project.model.MainPageContent getMainPageContent() {
        return MainPageContent;
    }

    /**
     * Обновление информации о проекте на главной странице
     */
    public void updateMainContent(com.example.Site_Project.model.MainPageContent newContent) {
        MainPageContent.setAuthor(newContent.getAuthor());
        MainPageContent.setGroup(newContent.getGroup());
        MainPageContent.setUniversity(newContent.getUniversity());
        MainPageContent.setDescription(newContent.getDescription());
    }

    /**
     * Поиск информации о студентах по строке.
     *
     * @param word - слово для поиска
     * @return Информация о студентах подходящее под строку поиска
     */
    public List<StudentContent> searchStudentInfoByString(String word) {
        return studentsInfo.stream()
                .filter(studentContent -> studentContent.getFio().contains(word))
                .toList();
    }

    /**
     * Получение информации о студенте по идентификатору
     *
     * @param id - уникальный идентификатор студента
     * @return Информация о студенте
     */
    public StudentContent getStudentContentById(Long id) {
        return studentsInfo.stream()
                .filter(studentContent -> studentContent.getId().equals(id))
                .findFirst()
                .orElseThrow();
    }

    /**
     * Получение информации о студентах
     *
     * @return Информация о всех студентах
     */
    public List<StudentContent> getStudentsContent() {
        return studentsInfo;
    }

    /**
     * Удаление студента по id
     *
     * @param id - уникальный идентификатор студента
     */
    public void deleteStudentById(Long id) {
        var student = getStudentContentById(id);
        studentsInfo.remove(student);
    }

    /**
     * Удаление всех студентов
     */
    public void deleteContentPage() {
        studentsInfo.removeIf(studentContent -> true);
    }

    public void updateStudentById(Long id, StudentContent newStudent) {
        var student = getStudentContentById(id);
        deleteStudentById(id);
        newStudent.setId(student.getId());
        studentsInfo.add(newStudent);
    }

    public void addStudentContent(StudentContent studentContent) {
        var student = new StudentContent(
                studentContent.getFio(),
                studentContent.getDateOfBirth(),
                studentContent.getAge(),
                studentContent.getWork()
        );
        studentsInfo.add(student);
    }
}
