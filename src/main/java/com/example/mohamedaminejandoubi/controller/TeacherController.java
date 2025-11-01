package com.example.mohamedaminejandoubi.controller;


import com.example.mohamedaminejandoubi.entity.Teacher;
import com.example.mohamedaminejandoubi.iservice.ITeacherService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teachers")
public class TeacherController {
    private final ITeacherService service;
    public TeacherController(ITeacherService service) { this.service = service; }

    @PostMapping("/add")
    public Teacher create(@RequestBody Teacher t) { return service.create(t); }
    @GetMapping("/{id}")
    public Teacher read(@PathVariable Long id) { return service.read(id); }
    @GetMapping public
    List<Teacher> readAll() { return service.readAll(); }
    @PutMapping("/{id}")
    public Teacher update(@PathVariable Long id, @RequestBody Teacher t) { return service.update(id, t); }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}
