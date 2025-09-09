package com.alumni.management.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "student_profiles")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", unique = true)
    private User user;

    private Integer expectedGraduationYear;

    @Column(columnDefinition = "TEXT")
    private String academicInterests; // JSON

    @Column(columnDefinition = "TEXT")
    private String careerGoals;

    @Column(columnDefinition = "TEXT")
    private String skills; // JSON

    @Column(columnDefinition = "TEXT")
    private String bio;

    private boolean isMentee;
}
