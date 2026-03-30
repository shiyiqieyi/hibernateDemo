package com.example.hibernatedemo.dto;

import java.util.List;

public class ClazzWithStudentsDTO {

    private Long id;
    private String name;
    private String grade;
    private List<StudentDTO> students;

    public ClazzWithStudentsDTO() {
    }

    public ClazzWithStudentsDTO(Long id, String name, String grade, List<StudentDTO> students) {
        this.id = id;
        this.name = name;
        this.grade = grade;
        this.students = students;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public List<StudentDTO> getStudents() {
        return students;
    }

    public void setStudents(List<StudentDTO> students) {
        this.students = students;
    }
}
