package com.alumni.management.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "alumni_profiles")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AlumniProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", unique = true)
    private User user;

    private Integer graduationYear;
    private String industry;

    @Column(columnDefinition = "TEXT")
    private String workHistory; // JSON stored as string

    @Column(columnDefinition = "TEXT")
    private String skills; // JSON stored as string

    @Column(columnDefinition = "TEXT")
    private String bio;

    private boolean isMentor;
}
