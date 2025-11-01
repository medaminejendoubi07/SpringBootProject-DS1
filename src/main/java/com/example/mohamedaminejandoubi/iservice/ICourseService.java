package com.example.mohamedaminejandoubi.iservice;

import com.example.mohamedaminejandoubi.entity.Course;

import java.util.List;

public interface ICourseService {
    Course create(Course c, Long teacherId);
    Course read(Long id);
    List<Course> readAll();
    Course update(Long id, Course c, Long teacherId);
    void delete(Long id);
}
