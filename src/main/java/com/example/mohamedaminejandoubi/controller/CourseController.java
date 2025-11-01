package com.example.mohamedaminejandoubi.controller;

import com.example.mohamedaminejandoubi.entity.Course;
import com.example.mohamedaminejandoubi.iservice.ICourseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {
    private final ICourseService service;
    public CourseController(ICourseService service) { this.service = service; }

    @PostMapping("/add")
    public Course create(@RequestBody Course c, @RequestParam Long teacherId) {
        return service.create(c, teacherId);
    }

    @GetMapping("/{id}") public Course read(@PathVariable Long id) { return service.read(id); }
    @GetMapping public List<Course> readAll() { return service.readAll(); }

    @PutMapping("/{id}")
    public Course update(@PathVariable Long id, @RequestBody Course c, @RequestParam Long teacherId) {
        return service.update(id, c, teacherId);
    }

    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { service.delete(id); }
}
