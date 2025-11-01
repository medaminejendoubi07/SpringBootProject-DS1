package com.example.mohamedaminejandoubi.repository;

import com.example.mohamedaminejandoubi.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
}
