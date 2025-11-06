package com.zombiecrisis.repository;

import com.zombiecrisis.entity.LevelProgress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LevelProgressRepository extends JpaRepository<LevelProgress, Long> {
    List<LevelProgress> findByUserId(Long userId);
    Optional<LevelProgress> findByUserIdAndLevelId(Long userId, Long levelId);
    Optional<LevelProgress> findByUserIdAndLevelLevelNumber(Long userId, Integer levelNumber);
    List<LevelProgress> findByUserIdAndIsPassed(Long userId, Boolean isPassed);
    List<LevelProgress> findByUserIdAndIsUnlocked(Long userId, Boolean isUnlocked);
}
