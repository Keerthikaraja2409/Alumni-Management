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

import com.alumni.management.entity.AlumniProfile;
import com.alumni.management.service.AlumniProfileService;



@RestController
@RequestMapping("/api/alumni-profiles")
public class AlumniProfileController {
    private final AlumniProfileService service;
    public AlumniProfileController(AlumniProfileService service) { this.service = service; }

    @PostMapping
    public AlumniProfile create(@RequestBody AlumniProfile profile) { return service.create(profile); }

    @GetMapping("/{id}")
    public AlumniProfile getById(@PathVariable Long id) { return service.getById(id); }

    @GetMapping
    public List<AlumniProfile> getAll() { return service.getAll(); }

    @PutMapping("/{id}")
    public AlumniProfile update(@PathVariable Long id, @RequestBody AlumniProfile profile) {
        return service.update(id, profile);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}
