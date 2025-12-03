package com.stringcode.task_mgt.user.service;

import com.stringcode.task_mgt.user.dto.ProfileImageResponseDto;
import org.springframework.web.multipart.MultipartFile;

public interface ProfileImageService {
    ProfileImageResponseDto uploadProfileImage(Long userId, MultipartFile file);
    void deleteProfileImage(Long userId);
    ProfileImageResponseDto getProfileImage(Long userId);
}
