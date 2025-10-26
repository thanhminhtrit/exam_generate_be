package com.sba301.exam_generate.service;

import com.sba301.exam_generate.payloads.request.LoginRequest;
import com.sba301.exam_generate.payloads.request.RegisterRequest;
import org.springframework.stereotype.Service;


public interface AuthService {
    void register(RegisterRequest registerRequest);
    String login(LoginRequest loginRequest);
}
