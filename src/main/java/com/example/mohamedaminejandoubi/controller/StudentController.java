package com.example.mohamedaminejandoubi.controller;

import com.example.mohamedaminejandoubi.entity.Student;
import com.example.mohamedaminejandoubi.iservice.IStudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final IStudentService service;
    public StudentController(IStudentService service) { this.service = service; }

    @PostMapping
    public Student create(@RequestBody Student s, @RequestParam Long courseId) {
        return service.create(s, courseId);
    }

    @GetMapping("/{id}") public Student read(@PathVariable Long id) { return service.read(id); }
    @GetMapping public List<Student> readAll() { return service.readAll(); }

    @PutMapping("/{id}")
    public Student update(@PathVariable Long id, @RequestBody Student s, @RequestParam Long courseId) {
        return service.update(id, s, courseId);
    }

    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { service.delete(id); }
}
