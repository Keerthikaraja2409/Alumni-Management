package com.alumni.management.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.alumni.management.entity.AlumniProfile;

public interface AlumniProfileRepository extends JpaRepository<AlumniProfile, Long> { }
