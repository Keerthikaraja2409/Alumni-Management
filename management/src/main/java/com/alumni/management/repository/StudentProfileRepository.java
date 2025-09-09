package com.alumni.management.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.alumni.management.entity.StudentProfile;

public interface StudentProfileRepository extends JpaRepository<StudentProfile, Long> { }
