package com.zombiecrisis.repository;

import com.zombiecrisis.entity.TaskLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TaskLogRepository extends JpaRepository<TaskLog, Long> {
    List<TaskLog> findByUserId(Long userId);
    Optional<TaskLog> findByUserIdAndTaskId(Long userId, Long taskId);
    List<TaskLog> findByUserIdAndIsCompleted(Long userId, Boolean isCompleted);
    List<TaskLog> findByUserIdAndRewardClaimed(Long userId, Boolean rewardClaimed);
}
