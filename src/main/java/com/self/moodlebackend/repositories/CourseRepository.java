package com.self.moodlebackend.repositories;

import com.self.moodlebackend.entities.CourseEntity;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<CourseEntity, UUID> {}
