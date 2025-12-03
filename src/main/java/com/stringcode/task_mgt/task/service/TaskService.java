package com.stringcode.task_mgt.task.service;

import com.stringcode.task_mgt.task.dto.TaskRequestDto;
import com.stringcode.task_mgt.task.dto.TaskResponseDto;

import java.util.List;

public interface TaskService {
    TaskResponseDto createTask(TaskRequestDto request);
    TaskResponseDto getTaskById(Long id);
    List<TaskResponseDto> getAllTasks();
    TaskResponseDto updateTask(Long id, TaskRequestDto request);
    void deleteTask(Long id);
}
