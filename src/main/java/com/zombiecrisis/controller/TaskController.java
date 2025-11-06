package com.zombiecrisis.controller;

import com.zombiecrisis.entity.Task;
import com.zombiecrisis.entity.TaskLog;
import com.zombiecrisis.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @GetMapping
    public ResponseEntity<List<Task>> getAllActiveTasks() {
        List<Task> tasks = taskService.getAllActiveTasks();
        return new ResponseEntity<>(tasks, HttpStatus.OK);
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<List<Task>> getTasksByType(@PathVariable String type) {
        List<Task> tasks = taskService.getTasksByType(type);
        return new ResponseEntity<>(tasks, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable Long id) {
        try {
            Task task = taskService.getTaskById(id);
            return new ResponseEntity<>(task, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody Task task) {
        try {
            Task createdTask = taskService.createTask(task);
            return new ResponseEntity<>(createdTask, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping
    public ResponseEntity<Task> updateTask(@RequestBody Task task) {
        try {
            Task updatedTask = taskService.updateTask(task);
            return new ResponseEntity<>(updatedTask, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        try {
            taskService.deleteTask(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    // Task Log Endpoints
    @GetMapping("/logs/user/{userId}")
    public ResponseEntity<List<TaskLog>> getTaskLogsByUserId(@PathVariable Long userId) {
        List<TaskLog> taskLogs = taskService.getTaskLogsByUserId(userId);
        return new ResponseEntity<>(taskLogs, HttpStatus.OK);
    }

    @GetMapping("/logs/user/{userId}/task/{taskId}")
    public ResponseEntity<TaskLog> getTaskLogByUserIdAndTaskId(@PathVariable Long userId, @PathVariable Long taskId) {
        try {
            TaskLog taskLog = taskService.getTaskLogByUserIdAndTaskId(userId, taskId);
            return new ResponseEntity<>(taskLog, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/logs/user/{userId}/completed")
    public ResponseEntity<List<TaskLog>> getCompletedTasksByUserId(@PathVariable Long userId) {
        List<TaskLog> taskLogs = taskService.getCompletedTasksByUserId(userId);
        return new ResponseEntity<>(taskLogs, HttpStatus.OK);
    }

    @GetMapping("/logs/user/{userId}/unclaimed")
    public ResponseEntity<List<TaskLog>> getUnclaimedTasksByUserId(@PathVariable Long userId) {
        List<TaskLog> taskLogs = taskService.getUnclaimedTasksByUserId(userId);
        return new ResponseEntity<>(taskLogs, HttpStatus.OK);
    }

    @PutMapping("/logs/user/{userId}/task/{taskId}/progress/{progress}")
    public ResponseEntity<TaskLog> updateTaskProgress(@PathVariable Long userId, @PathVariable Long taskId, @PathVariable Integer progress) {
        try {
            TaskLog taskLog = taskService.updateTaskProgress(userId, taskId, progress);
            return new ResponseEntity<>(taskLog, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/logs/user/{userId}/task/{taskId}/claim")
    public ResponseEntity<TaskLog> claimTaskReward(@PathVariable Long userId, @PathVariable Long taskId) {
        try {
            TaskLog taskLog = taskService.claimTaskReward(userId, taskId);
            return new ResponseEntity<>(taskLog, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
}
