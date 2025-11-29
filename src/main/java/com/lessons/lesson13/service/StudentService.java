package com.lessons.lesson13.service;

import com.lessons.lesson13.entity.Student;
import com.lessons.lesson13.mapper.StudentMapper;
import com.lessons.lesson13.model.StudentRequest;
import com.lessons.lesson13.model.StudentResponse;
import com.lessons.lesson13.repositroy.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    public StudentResponse createStudent(StudentRequest request) {
        Student student = studentMapper.toEntity(request);
        studentRepository.save(student);
        return studentMapper.toResponse(student);
    }

}
