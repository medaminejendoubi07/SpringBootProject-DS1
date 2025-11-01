package com.example.mohamedaminejandoubi.iservice;

import com.example.mohamedaminejandoubi.entity.Student;

import java.util.List;

public interface IStudentService {
    Student create(Student s, Long courseId);
    Student read(Long id);
    List<Student> readAll();
    Student update(Long id, Student s, Long courseId);
    void delete(Long id);
}
