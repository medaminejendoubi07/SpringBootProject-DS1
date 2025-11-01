package com.example.mohamedaminejandoubi.repository;

import com.example.mohamedaminejandoubi.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
}
