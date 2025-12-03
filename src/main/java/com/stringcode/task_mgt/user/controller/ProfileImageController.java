package com.stringcode.task_mgt.user.controller;

import com.stringcode.task_mgt.user.dto.ProfileImageResponseDto;
import com.stringcode.task_mgt.user.service.ProfileImageService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1/profile-images")
public class ProfileImageController {

    private final ProfileImageService profileImageService;

    public ProfileImageController(ProfileImageService profileImageService) {
        this.profileImageService = profileImageService;
    }


    @PostMapping(value = "/{userId}/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ProfileImageResponseDto> uploadProfileImage(
            @PathVariable Long userId,
            @RequestPart("file") MultipartFile file) {

        ProfileImageResponseDto dto = profileImageService.uploadProfileImage(userId, file);
        return ResponseEntity.ok(dto);
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> deleteProfileImage(@PathVariable Long userId) {
        profileImageService.deleteProfileImage(userId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{userId}")
    public ResponseEntity<ProfileImageResponseDto> getProfileImage(@PathVariable Long userId) {
        ProfileImageResponseDto dto = profileImageService.getProfileImage(userId);
        return ResponseEntity.ok(dto);
    }
}
