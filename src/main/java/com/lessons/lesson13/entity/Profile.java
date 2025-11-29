package com.lessons.lesson13.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class Profile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String phoneNumber;

    private String address;

    // bi-directional mapping -> optional
    @OneToOne(mappedBy = "profile", fetch = FetchType.LAZY)
    private Student student;

}
