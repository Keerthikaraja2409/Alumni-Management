package com.alumni.management.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.alumni.management.entity.PasswordResetToken;

public interface PasswordResetTokenRepository extends JpaRepository<PasswordResetToken, Long> { }
