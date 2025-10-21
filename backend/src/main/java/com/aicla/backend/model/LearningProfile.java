package com.aicla.backend.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class LearningProfile {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String preferredLanguage; // PYTHON/JAVA/C
    private int currentLevel;         // 1 = beginner

    @OneToOne
    @JoinColumn(name="user_id", nullable=false, unique=true)
    private User user;
}
