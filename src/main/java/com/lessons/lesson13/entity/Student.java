package com.lessons.lesson13.entity;

import jakarta.persistence.*;
import lombok.Builder;

@Builder
@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String password;

    private String email;

    // OneToOne and ManyToOne - default fetch type is EAGER
    @OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "profile_id")
    private Profile profile;

    // cascade type ALL -> student save/update/delete olanda profile da save olunsun

    // egearly loaded profile -> n+1 problem
    // select * from student where id=1
    // select * from profile where student_id=1


    public Student() {
    }

    public Student(Long id, String name, String password, String email, Profile profile) {
        this.id = id;
        this.name = name;
        this.password = password;
        this.email = email;
        this.profile = profile;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Profile getProfile() {
        return profile;
    }

    public void setProfile(Profile profile) {
        this.profile = profile;
    }
}
