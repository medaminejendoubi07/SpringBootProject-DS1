package com.example.mohamedaminejandoubi.service;

import com.example.mohamedaminejandoubi.entity.Teacher;
import com.example.mohamedaminejandoubi.iservice.ITeacherService;
import com.example.mohamedaminejandoubi.repository.TeacherRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class TeacherServiceImpl implements ITeacherService {
    private final TeacherRepository repo;

    public TeacherServiceImpl(TeacherRepository repo) { this.repo = repo; }
    @Override
    public Teacher create(Teacher t) { return repo.save(t); }
    @Override
    public Teacher read(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Teacher not found"));
    }
    @Override
    public List<Teacher> readAll() { return repo.findAll(); }
    @Override
    public Teacher update(Long id, Teacher t) {
        Teacher e = read(id);
        e.setName(t.getName());
        e.setSubject(t.getSubject());
        return repo.save(e);
    }
    @Override
    public void delete(Long id) { repo.deleteById(id); }
}
