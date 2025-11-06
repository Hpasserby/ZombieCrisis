package com.zombiecrisis.service.impl;

import com.zombiecrisis.entity.Task;
import com.zombiecrisis.entity.TaskLog;
import com.zombiecrisis.entity.User;
import com.zombiecrisis.repository.TaskLogRepository;
import com.zombiecrisis.repository.TaskRepository;
import com.zombiecrisis.repository.UserRepository;
import com.zombiecrisis.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class TaskServiceImpl implements TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private TaskLogRepository taskLogRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public List<Task> getAllActiveTasks() {
        return taskRepository.findByIsActive(true);
    }

    @Override
    public List<Task> getTasksByType(String taskType) {
        return taskRepository.findByTaskTypeAndIsActive(taskType, true);
    }

    @Override
    public Task getTaskById(Long taskId) {
        return taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));
    }

    @Override
    public Task createTask(Task task) {
        Date now = new Date();
        task.setCreateTime(now);
        task.setUpdateTime(now);
        task.setIsActive(true);
        return taskRepository.save(task);
    }

    @Override
    public Task updateTask(Task task) {
        Optional<Task> optionalTask = taskRepository.findById(task.getId());
        if (!optionalTask.isPresent()) {
            throw new RuntimeException("Task not found");
        }

        Task existingTask = optionalTask.get();
        existingTask.setName(task.getName());
        existingTask.setDescription(task.getDescription());
        existingTask.setTaskType(task.getTaskType());
        existingTask.setTargetValue(task.getTargetValue());
        existingTask.setGoldReward(task.getGoldReward());
        existingTask.setDiamondReward(task.getDiamondReward());
        existingTask.setExpReward(task.getExpReward());
        existingTask.setIsActive(task.getIsActive());
        existingTask.setUpdateTime(new Date());

        return taskRepository.save(existingTask);
    }

    @Override
    public void deleteTask(Long taskId) {
        taskRepository.deleteById(taskId);
    }

    @Override
    public List<TaskLog> getTaskLogsByUserId(Long userId) {
        return taskLogRepository.findByUserId(userId);
    }

    @Override
    public TaskLog getTaskLogByUserIdAndTaskId(Long userId, Long taskId) {
        return taskLogRepository.findByUserIdAndTaskId(userId, taskId)
                .orElseThrow(() -> new RuntimeException("Task log not found"));
    }

    @Override
    public List<TaskLog> getCompletedTasksByUserId(Long userId) {
        return taskLogRepository.findByUserIdAndIsCompleted(userId, true);
    }

    @Override
    public List<TaskLog> getUnclaimedTasksByUserId(Long userId) {
        return taskLogRepository.findByUserIdAndRewardClaimed(userId, false);
    }

    @Override
    public TaskLog updateTaskProgress(Long userId, Long taskId, Integer progress) {
        Optional<TaskLog> optionalTaskLog = taskLogRepository.findByUserIdAndTaskId(userId, taskId);
        TaskLog taskLog;

        if (optionalTaskLog.isPresent()) {
            taskLog = optionalTaskLog.get();
        } else {
            // Create new task log if not exists
            Task task = getTaskById(taskId);
            User user = userRepository.findById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            taskLog = new TaskLog();
            taskLog.setUser(user);
            taskLog.setTask(task);
            taskLog.setCurrentProgress(0);
            taskLog.setIsCompleted(false);
            taskLog.setRewardClaimed(false);
            Date now = new Date();
            taskLog.setCreateTime(now);
        }

        // Update progress
        taskLog.setCurrentProgress(progress);

        // Check if task is completed
        Task task = taskLog.getTask();
        if (progress >= task.getTargetValue() && !taskLog.getIsCompleted()) {
            taskLog.setIsCompleted(true);
            taskLog.setCompletedTime(new Date());
        }

        taskLog.setUpdateTime(new Date());
        return taskLogRepository.save(taskLog);
    }

    @Override
    public TaskLog claimTaskReward(Long userId, Long taskId) {
        TaskLog taskLog = getTaskLogByUserIdAndTaskId(userId, taskId);

        if (!taskLog.getIsCompleted() || taskLog.getRewardClaimed()) {
            throw new RuntimeException("Cannot claim reward");
        }

        // Update user's gold and diamonds
        User user = taskLog.getUser();
        Task task = taskLog.getTask();

        user.setGold(user.getGold() + task.getGoldReward());
        user.setDiamonds(user.getDiamonds() + task.getDiamondReward());
        userRepository.save(user);

        // Mark reward as claimed
        taskLog.setRewardClaimed(true);
        taskLog.setUpdateTime(new Date());
        return taskLogRepository.save(taskLog);
    }
}
