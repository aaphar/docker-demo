package com.lessons.lesson13.repositroy;

import com.lessons.lesson13.entity.Profile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfileRepository extends JpaRepository<Profile, Long> {
}
