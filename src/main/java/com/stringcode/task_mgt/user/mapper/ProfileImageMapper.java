package com.stringcode.task_mgt.user.mapper;


import com.stringcode.task_mgt.user.dto.ProfileImageRequestDto;
import com.stringcode.task_mgt.user.dto.ProfileImageResponseDto;
import com.stringcode.task_mgt.user.model.ProfileImage;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ProfileImageMapper {

    ProfileImageMapper INSTANCE = Mappers.getMapper(ProfileImageMapper.class);

    // request
    ProfileImage toEntity(ProfileImageRequestDto dto);

    // entity
    ProfileImageResponseDto toDto(ProfileImage entity);
}
