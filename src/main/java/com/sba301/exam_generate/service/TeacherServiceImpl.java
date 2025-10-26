package com.sba301.exam_generate.service;

import com.sba301.exam_generate.entity.AppUser;
import com.sba301.exam_generate.entity.Teacher;
import com.sba301.exam_generate.exception.DataNotFoundException;
import com.sba301.exam_generate.exception.InputException;
import com.sba301.exam_generate.payloads.request.CreateTeacherRequest;
import com.sba301.exam_generate.payloads.request.UpdateTeacherRequest;
import com.sba301.exam_generate.reporitory.AppUserRepository;
import com.sba301.exam_generate.reporitory.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.UUID;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Service
public class TeacherServiceImpl implements TeacherService{
    @Autowired
    private TeacherRepository teacherRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private AppUserRepository appUserRepository;

    @Override
    public List<Teacher> findAll() {
        return teacherRepository.findAll();
    }

    @Override
    public Teacher getById(UUID id) {
        return teacherRepository.findById(id).orElseThrow(()-> new DataNotFoundException("Teacher not found"));
    }

    @Override
    @Transactional
    public Teacher create(CreateTeacherRequest req) {
        AppUser user = new AppUser();

        if (appUserRepository.findByEmail(req.getEmail()).isPresent()) {
            throw  new InputException("Email already exists");
        }else
        {
            user.setEmail(req.getEmail());
            user.setPasswordHash(passwordEncoder.encode(req.getPassword()));
            user.setFullName(req.getFullName());
            user.setRole("TEACHER");
            user.setActive(true);
            user = appUserRepository.save(user);
        }
        if (teacherRepository.existsByUserId(user.getId())) {
            throw new InputException("Teacher profile already exists for this user");
        }

        Teacher t = Teacher.builder()
                .user(user)
                .school(req.getSchool())
                .preferences(req.getPreferences() == null ? null : new HashMap<>(req.getPreferences()))
                .build();

        return teacherRepository.save(t);
    }

    @Override
    @Transactional
    public Teacher update(UUID id, UpdateTeacherRequest req) {
        Teacher t = teacherRepository.findById(id)
                .orElseThrow(() -> new DataNotFoundException("Teacher not found"));

        if (req.getSchool() != null) t.setSchool(req.getSchool());
        if (req.getPreferences() != null) t.setPreferences(new HashMap<>(req.getPreferences()));

        return t;
    }

    @Override
    public void delete(UUID id) {
        if (!teacherRepository.existsById(id)) throw new DataNotFoundException("Teacher not found");
        teacherRepository.deleteById(id);
        teacherRepository.flush();
    }
}
