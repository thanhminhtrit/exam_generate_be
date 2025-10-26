package com.sba301.exam_generate.service;

import com.sba301.exam_generate.entity.AppUser;
import com.sba301.exam_generate.entity.Teacher;
import com.sba301.exam_generate.exception.DataNotFoundException;
import com.sba301.exam_generate.exception.InputException;
import com.sba301.exam_generate.payloads.request.LoginRequest;
import com.sba301.exam_generate.payloads.request.RegisterRequest;
import com.sba301.exam_generate.reporitory.AppUserRepository;
import com.sba301.exam_generate.reporitory.TeacherRepository;
import com.sba301.exam_generate.utils.JwtHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class AuthServiceImpl implements AuthService {
    @Autowired
    private AppUserRepository appUserRepository;

    @Autowired
    private TeacherRepository teacherRepository;

    @Autowired
    private JwtHelper jwtHelper;

    @Autowired
    private PasswordEncoder passwordEncoder;


    @Override
    public void register(RegisterRequest req) {
        if (req.getEmail() == null || req.getEmail().isBlank()
                || req.getPassword() == null || req.getPassword().isBlank()) {
            throw new IllegalArgumentException("email & password are required");
        }
        if (appUserRepository.existsByEmail(req.getEmail())) {
            throw new DataNotFoundException("Email already registered");
        }

        String role = (req.getRole() == null || req.getRole().isBlank()) ? "TEACHER" : req.getRole().toUpperCase();

        AppUser user = AppUser.builder()
                .email(req.getEmail().trim().toLowerCase())
                .passwordHash(passwordEncoder.encode(req.getPassword()))
                .fullName(req.getFullName())
                .role(role)
                .active(true)
                .build();
        user = appUserRepository.save(user);

        if ("TEACHER".equals(role)) {
            Teacher t = Teacher.builder()
                    .user(user)
                    .school(req.getSchool())
                    .build();
            teacherRepository.save(t);
        }
    }

    @Override
    public String login(LoginRequest req) {
        if (req.getEmail() == null || req.getPassword() == null) {
            throw new IllegalArgumentException("email & password are required");
        }
        AppUser user = appUserRepository.findByEmail(req.getEmail().trim().toLowerCase())
                .orElseThrow(() -> new DataNotFoundException("Email not registered"));
        if (!user.getActive()) {
            throw new InputException("User is inactive. Please contact admin.");
        }
        if (!passwordEncoder.matches(req.getPassword(), user.getPasswordHash())) {
            throw new InputException("Invalid password");
        }
        return jwtHelper.generateToken(user.getEmail(), Map.of("uid", user.getId().toString(), "role", user.getRole())
        );
    }
}
