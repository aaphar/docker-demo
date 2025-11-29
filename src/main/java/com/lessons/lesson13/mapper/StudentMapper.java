package com.lessons.lesson13.mapper;

import com.lessons.lesson13.entity.Profile;
import com.lessons.lesson13.entity.Student;
import com.lessons.lesson13.model.StudentRequest;
import com.lessons.lesson13.model.StudentResponse;
import org.springframework.stereotype.Component;

@Component
public class StudentMapper { // Student entity -> studentDTO cevirmek ucun

    // request DTO -> entity
    public Student toEntity(StudentRequest dto) {
        Student student = new Student();
        student.setName(dto.getName());
        student.setEmail(dto.getEmail());
        student.setPassword(dto.getPassword()); // Aphar123 -> hashed password
        student.setEmail(dto.getEmail());

        if (dto.getProfileRequest() != null) {
            Profile profile = new Profile();
            profile.setPhoneNumber(dto.getProfileRequest().getPhoneNumber());
            profile.setAddress(dto.getProfileRequest().getAddress());

            // cascade-> ALL
            profile.setStudent(student);   // back-reference
            student.setProfile(profile);
        }

        return student;
    }

    // entity -> response DTO
    public StudentResponse toResponse(Student student) {
        Profile profile = student.getProfile();
        // if else statement-> ternary operator
        String phone = profile != null ? profile.getPhoneNumber() : null;
        String address = profile != null ? profile.getAddress() : null;

        return StudentResponse.builder()
                .id(student.getId())
                .name(student.getName())
                .email(student.getEmail())
                .phoneNumber(phone)
                .address(address)
                .build();
    }

}
