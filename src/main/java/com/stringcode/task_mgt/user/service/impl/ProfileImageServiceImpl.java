package com.stringcode.task_mgt.user.service.impl;

import com.stringcode.task_mgt.cloudinary.service.CloudinaryService;
import com.stringcode.task_mgt.common.exception.ImageUploadException;
import com.stringcode.task_mgt.common.exception.ResourceNotFoundException;
import com.stringcode.task_mgt.user.dto.ProfileImageResponseDto;
import com.stringcode.task_mgt.user.mapper.ProfileImageMapper;
import com.stringcode.task_mgt.user.model.ProfileImage;
import com.stringcode.task_mgt.user.model.User;
import com.stringcode.task_mgt.user.repository.ProfileImageRepository;
import com.stringcode.task_mgt.user.repository.UserRepository;
import com.stringcode.task_mgt.user.service.ProfileImageService;
import com.stringcode.task_mgt.utils.ImageValidator;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;
@Service
@Transactional
public class ProfileImageServiceImpl implements ProfileImageService {

    private final ProfileImageRepository profileImageRepository;
    private final UserRepository userRepository;
    private final CloudinaryService cloudinaryService;
    private final ProfileImageMapper profileImageMapper;

    private static final String FOLDER_PREFIX = "users/avatars";

    public ProfileImageServiceImpl(ProfileImageRepository profileImageRepository,
                                   UserRepository userRepository,
                                   CloudinaryService cloudinaryService,
                                   ProfileImageMapper profileImageMapper) {
        this.profileImageRepository = profileImageRepository;
        this.userRepository = userRepository;
        this.cloudinaryService = cloudinaryService;
        this.profileImageMapper = profileImageMapper;
    }

    @Override
    public ProfileImageResponseDto uploadProfileImage(Long userId, MultipartFile file) {

        try {
            ImageValidator.validate(file);
        } catch (IllegalArgumentException ex) {
            throw new ImageUploadException("Invalid image: " + ex.getMessage(), ex);
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        profileImageRepository.findByUserId(userId).ifPresent(existing -> {
            try {
                cloudinaryService.destroy(existing.getPublicId());
            } catch (IOException e) {
                System.err.println("Warning: failed to destroy old image: " + e.getMessage());
            }
            profileImageRepository.delete(existing);
        });

        Map<String, Object> result;
        try {
            result = cloudinaryService.upload(file, FOLDER_PREFIX);
        } catch (IOException e) {
            throw new ImageUploadException("Failed to upload to Cloudinary", e);
        }

        String publicId = (String) result.get("public_id");
        String secureUrl = (String) result.get("secure_url");
        String format = result.get("format") != null ? result.get("format").toString() : file.getContentType();
        Long bytes = result.get("bytes") != null ? Long.valueOf(result.get("bytes").toString()) : file.getSize();

        ProfileImage saved = ProfileImage.builder()
                .userId(userId)
                .url(secureUrl)
                .publicId(publicId)
                .fileType(format)
                .fileSize(bytes)
                .build();

        ProfileImage persisted = profileImageRepository.save(saved);

        user.setProfileImageId(persisted.getId());
        userRepository.save(user);

        return profileImageMapper.toDto(persisted);
    }

    @Override
    public void deleteProfileImage(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        profileImageRepository.findByUserId(userId).ifPresent(existing -> {
            try {
                cloudinaryService.destroy(existing.getPublicId());
            } catch (IOException e) {
                throw new ImageUploadException("Failed to delete image from Cloud provider", e);
            }
            profileImageRepository.delete(existing);
        });

        user.setProfileImageId(null);
        userRepository.save(user);
    }

    @Override
    public ProfileImageResponseDto getProfileImage(Long userId) {
        ProfileImage pi = profileImageRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Profile image not found for user id: " + userId));
        return profileImageMapper.toDto(pi);
    }
}
