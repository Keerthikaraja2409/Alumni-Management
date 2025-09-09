package com.alumni.management.controller;



import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.alumni.management.entity.StudentProfile;
import com.alumni.management.service.StudentProfileService;

@RestController
@RequestMapping("/api/student-profiles")
public class StudentProfileController {
    private final StudentProfileService service;
    public StudentProfileController(StudentProfileService service) { this.service = service; }

    @PostMapping
    public StudentProfile create(@RequestBody StudentProfile profile) { return service.create(profile); }

    @GetMapping("/{id}")
    public StudentProfile getById(@PathVariable Long id) { return service.getById(id); }

    @GetMapping
    public List<StudentProfile> getAll() { return service.getAll(); }

    @PutMapping("/{id}")
    public StudentProfile update(@PathVariable Long id, @RequestBody StudentProfile profile) {
        return service.update(id, profile);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}
