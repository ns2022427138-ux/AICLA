package com.aicla.backend.repository;

import com.aicla.backend.model.LearningProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LearningProfileRepository extends JpaRepository<LearningProfile, Long> {}

