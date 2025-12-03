package com.stringcode.task_mgt.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;


@Data
public class UserRequestDto {
    @NotBlank(message = "username is required")
    private String username;
    @Email(message = "email must be valid")
    private String email;
    @NotBlank(message = "full name  is required")
    private String fullName;
}
