package com.lessons.lesson13.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class StudentResponse {

    private Long id;

    private String name;

    private String email;

    private String phoneNumber;

    private String address;
}
