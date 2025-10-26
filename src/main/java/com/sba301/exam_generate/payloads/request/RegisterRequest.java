package com.sba301.exam_generate.payloads.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RegisterRequest {
    @NotNull(message = "Email cannot be null")
    @Email(message = "Email should be valid")
    private String email;
    @NotNull(message = "Password cannot be null")
    private String password;
    @NotNull(message = "Full name cannot be null")
    private String fullName;
    @NotNull(message = "Role cannot be null")
    private String role = "TEACHER";
    @NotNull(message = "School cannot be null")
    private String school;
}
