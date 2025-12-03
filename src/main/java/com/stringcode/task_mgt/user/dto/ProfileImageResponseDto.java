package com.stringcode.task_mgt.user.dto;


import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ProfileImageResponseDto {

    private Long id;
    private Long userId;
    private String url;
    private String publicId;
    private String fileType;
    private Long fileSize;
    private LocalDateTime uploadedAt;

}

