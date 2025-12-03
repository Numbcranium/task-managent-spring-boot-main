package com.stringcode.task_mgt.task.mapper;

import com.stringcode.task_mgt.task.dto.TaskRequestDto;
import com.stringcode.task_mgt.task.dto.TaskResponseDto;
import com.stringcode.task_mgt.task.models.Task;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TaskMapper {
    Task toEntity(TaskRequestDto dto);
    TaskResponseDto toDto(Task entity);
}
