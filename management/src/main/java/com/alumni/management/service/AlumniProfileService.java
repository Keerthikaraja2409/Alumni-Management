package com.alumni.management.service;

import com.alumni.management.entity.AlumniProfile;
import com.alumni.management.repository.AlumniProfileRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AlumniProfileService {

    private final AlumniProfileRepository alumniProfileRepository;

    public AlumniProfileService(AlumniProfileRepository alumniProfileRepository) {
        this.alumniProfileRepository = alumniProfileRepository;
    }

    public AlumniProfile create(AlumniProfile alumniProfile) {
        return alumniProfileRepository.save(alumniProfile);
    }

    public AlumniProfile update(Long id, AlumniProfile alumniProfile) {
        alumniProfile.setId(id);
        return alumniProfileRepository.save(alumniProfile);
    }

    public void delete(Long id) {
        alumniProfileRepository.deleteById(id);
    }

    public AlumniProfile getById(Long id) {
        return alumniProfileRepository.findById(id).orElse(null);
    }

    public List<AlumniProfile> getAll() {
        return alumniProfileRepository.findAll();
    }
}
