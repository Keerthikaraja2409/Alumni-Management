package com.alumni.management.service;

import com.alumni.management.entity.PasswordResetToken;
import com.alumni.management.repository.PasswordResetTokenRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PasswordResetTokenService {

    private final PasswordResetTokenRepository tokenRepository;
    public PasswordResetTokenService(PasswordResetTokenRepository tokenRepository) {
        this.tokenRepository = tokenRepository;
    }

    public PasswordResetToken create(PasswordResetToken token) {
        return tokenRepository.save(token);
    }

    public PasswordResetToken update(Long id, PasswordResetToken token) {
        token.setId(id);
        return tokenRepository.save(token);
    }

    public void delete(Long id) {
        tokenRepository.deleteById(id);
    }

    public PasswordResetToken getById(Long id) {
        return tokenRepository.findById(id).orElse(null);
    }

    public List<PasswordResetToken> getAll() {
        return tokenRepository.findAll();
    }
}
