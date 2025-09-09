package com.alumni.management.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alumni.management.entity.Connection;
import com.alumni.management.service.ConnectionService;



@RestController
@RequestMapping("/api/connections")
public class ConnectionController {
    private final ConnectionService service;
    public ConnectionController(ConnectionService service) { this.service = service; }

    @PostMapping
    public Connection create(@RequestBody Connection connection) { return service.create(connection); }

    @GetMapping("/{id}")
    public Connection getById(@PathVariable Long id) { return service.getById(id); }

    @GetMapping
    public List<Connection> getAll() { return service.getAll(); }

    @PutMapping("/{id}")
    public Connection update(@PathVariable Long id, @RequestBody Connection connection) {
        return service.update(id, connection);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}
