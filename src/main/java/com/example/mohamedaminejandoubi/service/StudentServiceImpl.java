package com.example.mohamedaminejandoubi.service;

import com.example.mohamedaminejandoubi.entity.Course;
import com.example.mohamedaminejandoubi.entity.Student;
import com.example.mohamedaminejandoubi.iservice.IStudentService;
import com.example.mohamedaminejandoubi.repository.CourseRepository;
import com.example.mohamedaminejandoubi.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class StudentServiceImpl implements IStudentService {
    private final StudentRepository studentRepo;
    private final CourseRepository courseRepo;

    public StudentServiceImpl(StudentRepository studentRepo, CourseRepository courseRepo) {
        this.studentRepo = studentRepo;
        this.courseRepo = courseRepo;
    }
    @Override
    public Student create(Student s, Long courseId) {
        Course c = courseRepo.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        s.setCourse(c);
        return studentRepo.save(s);
    }

    @Override public Student read(Long id) {
        return studentRepo.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));
    }
    @Override public List<Student> readAll() { return studentRepo.findAll(); }

    @Override
    public Student update(Long id, Student s, Long courseId) {
        Student e = read(id);
        e.setName(s.getName());
        e.setAge(s.getAge());
        Course c = courseRepo.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        e.setCourse(c);
        return studentRepo.save(e);
    }

    @Override public void delete(Long id) { studentRepo.deleteById(id); }
}
