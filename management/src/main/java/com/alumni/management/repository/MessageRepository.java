package com.alumni.management.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.alumni.management.entity.Message;

public interface MessageRepository extends JpaRepository<Message, Long> { }
