package com.zombiecrisis.service;

import com.zombiecrisis.entity.Task;
import com.zombiecrisis.entity.TaskLog;

import java.util.List;

public interface TaskService {
    List<Task> getAllActiveTasks();
    List<Task> getTasksByType(String taskType);
    Task getTaskById(Long taskId);
    Task createTask(Task task);
    Task updateTask(Task task);
    void deleteTask(Long taskId);

    // Task Log Methods
    List<TaskLog> getTaskLogsByUserId(Long userId);
    TaskLog getTaskLogByUserIdAndTaskId(Long userId, Long taskId);
    List<TaskLog> getCompletedTasksByUserId(Long userId);
    List<TaskLog> getUnclaimedTasksByUserId(Long userId);
    TaskLog updateTaskProgress(Long userId, Long taskId, Integer progress);
    TaskLog claimTaskReward(Long userId, Long taskId);
}
