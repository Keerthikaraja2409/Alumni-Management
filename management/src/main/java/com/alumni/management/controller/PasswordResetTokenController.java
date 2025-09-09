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

import com.alumni.management.entity.PasswordResetToken;
import com.alumni.management.service.PasswordResetTokenService;



@RestController
@RequestMapping("/api/password-tokens")
public class PasswordResetTokenController {
    private final PasswordResetTokenService service;
    public PasswordResetTokenController(PasswordResetTokenService service) { this.service = service; }

    @PostMapping
    public PasswordResetToken create(@RequestBody PasswordResetToken token) { return service.create(token); }

    @GetMapping("/{id}")
    public PasswordResetToken getById(@PathVariable Long id) { return service.getById(id); }

    @GetMapping
    public List<PasswordResetToken> getAll() { return service.getAll(); }

    @PutMapping("/{id}")
    public PasswordResetToken update(@PathVariable Long id, @RequestBody PasswordResetToken token) {
        return service.update(id, token);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}
