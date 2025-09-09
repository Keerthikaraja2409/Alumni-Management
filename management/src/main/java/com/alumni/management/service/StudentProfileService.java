package com.alumni.management.service;

import com.alumni.management.entity.StudentProfile;
import com.alumni.management.repository.StudentProfileRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentProfileService {

    private final StudentProfileRepository studentProfileRepository;
    public StudentProfileService(StudentProfileRepository studentProfileRepository) {
        this.studentProfileRepository = studentProfileRepository;
    }

    public StudentProfile create(StudentProfile profile) {
        return studentProfileRepository.save(profile);
    }

    public StudentProfile update(Long id, StudentProfile profile) {
        profile.setId(id);
        return studentProfileRepository.save(profile);
    }

    public void delete(Long id) {
        studentProfileRepository.deleteById(id);
    }

    public StudentProfile getById(Long id) {
        return studentProfileRepository.findById(id).orElse(null);
    }

    public List<StudentProfile> getAll() {
        return studentProfileRepository.findAll();
    }
}
