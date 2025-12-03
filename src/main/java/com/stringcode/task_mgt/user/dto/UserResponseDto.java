package com.stringcode.task_mgt.user.dto;

import lombok.Data;


@Data
public class UserResponseDto {
    private Long id;
    private String username;
    private String email;
    private String fullName;
}
