package com.lessons.lesson13.repositroy;

import com.lessons.lesson13.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
