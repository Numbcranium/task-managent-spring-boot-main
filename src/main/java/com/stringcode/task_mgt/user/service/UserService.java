package com.stringcode.task_mgt.user.service;

import com.stringcode.task_mgt.user.dto.UserRequestDto;
import com.stringcode.task_mgt.user.dto.UserResponseDto;

import java.util.List;

public interface UserService {
    UserResponseDto createUser(UserRequestDto request);
    UserResponseDto getUserById(Long id);
    List<UserResponseDto> getAllUsers();
    UserResponseDto updateUser(Long id, UserRequestDto request);
    void deleteUser(Long id);
}
