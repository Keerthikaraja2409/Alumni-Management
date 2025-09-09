package com.alumni.management.service;

import com.alumni.management.entity.Connection;
import com.alumni.management.repository.ConnectionRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ConnectionService {

    private final ConnectionRepository connectionRepository;
    public ConnectionService(ConnectionRepository connectionRepository) {
        this.connectionRepository = connectionRepository;
    }

    public Connection create(Connection connection) {
        return connectionRepository.save(connection);
    }

    public Connection update(Long id, Connection connection) {
        connection.setId(id);
        return connectionRepository.save(connection);
    }

    public void delete(Long id) {
        connectionRepository.deleteById(id);
    }

    public Connection getById(Long id) {
        return connectionRepository.findById(id).orElse(null);
    }

    public List<Connection> getAll() {
        return connectionRepository.findAll();
    }
}
