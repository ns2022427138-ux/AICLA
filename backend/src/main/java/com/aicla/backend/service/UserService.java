package com.aicla.backend.service;

import com.aicla.backend.dto.CreateUserRequest;
import com.aicla.backend.dto.UserDto;
import com.aicla.backend.model.User;
import com.aicla.backend.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class UserService {

    private final UserRepository users;

    public UserService(UserRepository users) {
        this.users = users;
    }

    @Transactional
    public UserDto create(CreateUserRequest req) {
        if (users.existsByEmail(req.email())) {
            throw new IllegalArgumentException("Bu email allaqachon ro‘yxatdan o‘tgan: " + req.email());
        }

        User entity = User.builder()
                .username(req.username())  // optional
                .email(req.email())
                .password(req.password())  // ⚠️ keyin BCrypt bilan xeshlaymiz
                .build();

        User saved = users.save(entity);
        return toDto(saved);
    }

    public List<UserDto> findAll() {
        return users.findAll().stream().map(this::toDto).toList();
    }

    public UserDto findByEmail(String email) {
        User u = users.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User topilmadi: " + email));
        return toDto(u);
    }

    @Transactional
    public void deleteByEmail(String email) {
        User u = users.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User topilmadi: " + email));
        users.delete(u);
    }

    private UserDto toDto(User u) {
        return new UserDto(u.getId(), u.getUsername(), u.getEmail());
    }
}
