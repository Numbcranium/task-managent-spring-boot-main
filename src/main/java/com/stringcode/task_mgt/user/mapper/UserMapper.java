package com.stringcode.task_mgt.user.mapper;


import com.stringcode.task_mgt.user.model.User;
import com.stringcode.task_mgt.user.dto.UserRequestDto;
import com.stringcode.task_mgt.user.dto.UserResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;


@Mapper(componentModel = "spring")
public interface UserMapper {
    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);
    User toEntity(UserRequestDto dto);
    UserResponseDto toDto(User entity);
}
