package com.stringcode.task_mgt.task.repository;

import com.stringcode.task_mgt.task.models.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


public interface TaskRepository extends JpaRepository<Task, Long> {
}
