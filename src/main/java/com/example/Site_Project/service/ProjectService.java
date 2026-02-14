package com.example.Site_Project.service;

import com.example.Site_Project.model.PageContent;
import com.example.Site_Project.model.StudentContent;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProjectService {
    private final PageContent content = new PageContent();
    private final List<StudentContent> studentsInfo = new ArrayList<>();

    @PostConstruct
    public void init(){
        content.setAuthor("Zinkin A. A.");
        content.setGroup("21-POz");
        content.setUniversity("NGTU");
        content.setDescription("Проект для отображения списка группы учащихся в текущей группе");

        studentsInfo.addAll(
                List.of(
                        new StudentContent(
                                "Зинкин Алексей Алексеевич",
                                LocalDate.of(2006,5,10),
                                19,
                                "None"
                        ),
                        new StudentContent(
                                "Зинкин Дмитрий Александрович",
                                LocalDate.now(),
                                26,
                                "None"
                        )
                )
        );
    }

    /**
     * Получение информации о проекте на главной странице
     */
    public PageContent getMainContent() {
        return content;
    }

    /**
     * Обновление информации о проекте на главной странице
     */
    public void updateMainContent(PageContent newContent) {
        content.setAuthor(newContent.getAuthor());
        content.setGroup(newContent.getGroup());
        content.setUniversity(newContent.getUniversity());
        content.setDescription(newContent.getDescription());
    }

    /**
     * Поиск информации о студентах по строке.
     * @param word - слово для поиска
     * @return Информация о студентах подходящее под строку поиска
     */
    public List<StudentContent> searchStudentInfoByString(String word){
        return studentsInfo.stream()
                .filter(studentContent -> studentContent.getFio().contains(word))
                .toList();
    }

    /**
     * Получение информации о студенте по идентификатору
     * @param id - уникальный идентификатор студента
     * @return Информация о студенте
     */
    public StudentContent getStudentContentById(Long id){
        return studentsInfo.stream()
                .filter(studentContent -> studentContent.getId().equals(id))
                .findFirst()
                .orElseThrow();
    }

    /**
     * Получение информации о студентах
     * @return Информация о всех студентах
     */
    public List<StudentContent> getStudentsContent(){
        return studentsInfo;
    }

    /**
     * Удаление студента по id
     * @param id - уникальный идентификатор студента
     */
    public void deleteStudentById(Long id){
        var student = getStudentContentById(id);
        studentsInfo.remove(student);
    }

    /**
     * Удаление всех студентов
     */
    public void deleteContentPage(){
        studentsInfo.removeIf(studentContent -> true);
    }

    public void updateStudentById(Long id, StudentContent newStudent){
        var student = getStudentContentById(id);
        deleteStudentById(id);
        newStudent.setId(student.getId());
        studentsInfo.add(newStudent);
    }

    public void addStudentContent(StudentContent studentContent){
        var student = new StudentContent(
                studentContent.getFio(),
                studentContent.getDateOfBirth(),
                studentContent.getYears(),
                studentContent.getWork()
        );
        studentsInfo.add(student);
    }
}
