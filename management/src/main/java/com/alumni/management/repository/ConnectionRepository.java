package com.alumni.management.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.alumni.management.entity.Connection;

public interface ConnectionRepository extends JpaRepository<Connection, Long> { }
