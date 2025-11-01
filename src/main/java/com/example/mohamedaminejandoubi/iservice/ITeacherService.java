package com.example.mohamedaminejandoubi.iservice;

import com.example.mohamedaminejandoubi.entity.Teacher;

import java.util.List;

public interface ITeacherService {
    Teacher create(Teacher t);
    Teacher read(Long id);
    List<Teacher> readAll();
    Teacher update(Long id, Teacher t);
    void delete(Long id);
}
