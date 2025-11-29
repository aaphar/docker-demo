package com.lessons.lesson13.controller;

import com.lessons.lesson13.model.StudentRequest;
import com.lessons.lesson13.model.StudentResponse;
import com.lessons.lesson13.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @PostMapping
    public ResponseEntity<?> createStudent(
            @Valid @RequestBody StudentRequest dto,
            BindingResult bindingResult
    ) {
        StudentResponse response = studentService.createStudent(dto);
        if (bindingResult.hasFieldErrors()) {
            return ResponseEntity.badRequest().body(bindingResult.getFieldError());
        }
        return ResponseEntity.ok(response);
    }

}
