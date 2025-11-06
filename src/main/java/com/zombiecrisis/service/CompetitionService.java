package com.zombiecrisis.service;

import com.zombiecrisis.entity.Level;
import com.zombiecrisis.entity.LevelProgress;
import com.zombiecrisis.entity.Ranking;

import java.util.List;

public interface CompetitionService {
    // Level Methods
    List<Level> getAllActiveLevels();
    List<Level> getLevelsByDifficulty(String difficulty);
    Level getLevelById(Long levelId);
    Level getLevelByNumber(Integer levelNumber);
    Level createLevel(Level level);
    Level updateLevel(Level level);
    void deleteLevel(Long levelId);

    // Level Progress Methods
    List<LevelProgress> getLevelProgressByUserId(Long userId);
    LevelProgress getLevelProgressByUserIdAndLevelId(Long userId, Long levelId);
    LevelProgress getLevelProgressByUserIdAndLevelNumber(Long userId, Integer levelNumber);
    List<LevelProgress> getPassedLevelsByUserId(Long userId);
    List<LevelProgress> getUnlockedLevelsByUserId(Long userId);
    LevelProgress unlockLevel(Long userId, Integer levelNumber);
    LevelProgress updateLevelProgress(Long userId, Integer levelNumber, Integer score, Integer time);

    // Ranking Methods
    List<Ranking> getGlobalRankingByScore();
    List<Ranking> getGlobalRankingByLevels();
    List<Ranking> getGlobalRankingByKills();
    List<Ranking> getTop10Ranking();
    Ranking getRankingByUserId(Long userId);
    Ranking updateRanking(Long userId, Integer score, Integer levels, Integer kills);
}
