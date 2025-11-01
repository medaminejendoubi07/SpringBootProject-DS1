package com.example.mohamedaminejandoubi.service;

import com.example.mohamedaminejandoubi.entity.Course;
import com.example.mohamedaminejandoubi.entity.Teacher;
import com.example.mohamedaminejandoubi.iservice.ICourseService;
import com.example.mohamedaminejandoubi.repository.CourseRepository;
import com.example.mohamedaminejandoubi.repository.TeacherRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CourseServiceImpl implements ICourseService {
    private final CourseRepository courseRepo;
    private final TeacherRepository teacherRepo;

    public CourseServiceImpl(CourseRepository courseRepo, TeacherRepository teacherRepo) {
        this.courseRepo = courseRepo;
        this.teacherRepo = teacherRepo;
    }

    @Override
    public Course create(Course c, Long teacherId) {
        Teacher t = teacherRepo.findById(teacherId)
                .orElseThrow(() -> new RuntimeException("Teacher not found"));
        c.setTeacher(t);
        return courseRepo.save(c);
    }

    @Override public Course read(Long id) {
        return courseRepo.findById(id).orElseThrow(() -> new RuntimeException("Course not found"));
    }

    @Override public List<Course> readAll() { return courseRepo.findAll(); }

    @Override
    public Course update(Long id, Course c, Long teacherId) {
        Course e = read(id);
        e.setTitle(c.getTitle());
        e.setDescription(c.getDescription());
        Teacher t = teacherRepo.findById(teacherId)
                .orElseThrow(() -> new RuntimeException("Teacher not found"));
        e.setTeacher(t);
        return courseRepo.save(e);
    }

    @Override public void delete(Long id) { courseRepo.deleteById(id); }
}
