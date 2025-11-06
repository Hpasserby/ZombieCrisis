package com.zombiecrisis.service.impl;

import com.zombiecrisis.entity.Level;
import com.zombiecrisis.entity.LevelProgress;
import com.zombiecrisis.entity.Ranking;
import com.zombiecrisis.entity.User;
import com.zombiecrisis.repository.LevelProgressRepository;
import com.zombiecrisis.repository.LevelRepository;
import com.zombiecrisis.repository.RankingRepository;
import com.zombiecrisis.repository.UserRepository;
import com.zombiecrisis.service.CompetitionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class CompetitionServiceImpl implements CompetitionService {

    @Autowired
    private LevelRepository levelRepository;

    @Autowired
    private LevelProgressRepository levelProgressRepository;

    @Autowired
    private RankingRepository rankingRepository;

    @Autowired
    private UserRepository userRepository;

    // Level Methods
    @Override
    public List<Level> getAllActiveLevels() {
        return levelRepository.findByIsActive(true);
    }

    @Override
    public List<Level> getLevelsByDifficulty(String difficulty) {
        return levelRepository.findByDifficultyAndIsActive(difficulty, true);
    }

    @Override
    public Level getLevelById(Long levelId) {
        return levelRepository.findById(levelId)
                .orElseThrow(() -> new RuntimeException("Level not found"));
    }

    @Override
    public Level getLevelByNumber(Integer levelNumber) {
        return levelRepository.findByLevelNumber(levelNumber)
                .orElseThrow(() -> new RuntimeException("Level not found"));
    }

    @Override
    public Level createLevel(Level level) {
        Date now = new Date();
        level.setCreateTime(now);
        level.setUpdateTime(now);
        level.setIsActive(true);
        return levelRepository.save(level);
    }

    @Override
    public Level updateLevel(Level level) {
        Optional<Level> optionalLevel = levelRepository.findById(level.getId());
        if (!optionalLevel.isPresent()) {
            throw new RuntimeException("Level not found");
        }

        Level existingLevel = optionalLevel.get();
        existingLevel.setName(level.getName());
        existingLevel.setDescription(level.getDescription());
        existingLevel.setDifficulty(level.getDifficulty());
        existingLevel.setEnemyCount(level.getEnemyCount());
        existingLevel.setTimeLimit(level.getTimeLimit());
        existingLevel.setGoldReward(level.getGoldReward());
        existingLevel.setDiamondReward(level.getDiamondReward());
        existingLevel.setExpReward(level.getExpReward());
        existingLevel.setIsActive(level.getIsActive());
        existingLevel.setUpdateTime(new Date());

        return levelRepository.save(existingLevel);
    }

    @Override
    public void deleteLevel(Long levelId) {
        levelRepository.deleteById(levelId);
    }

    // Level Progress Methods
    @Override
    public List<LevelProgress> getLevelProgressByUserId(Long userId) {
        return levelProgressRepository.findByUserId(userId);
    }

    @Override
    public LevelProgress getLevelProgressByUserIdAndLevelId(Long userId, Long levelId) {
        return levelProgressRepository.findByUserIdAndLevelId(userId, levelId)
                .orElseThrow(() -> new RuntimeException("Level progress not found"));
    }

    @Override
    public LevelProgress getLevelProgressByUserIdAndLevelNumber(Long userId, Integer levelNumber) {
        return levelProgressRepository.findByUserIdAndLevelLevelNumber(userId, levelNumber)
                .orElseThrow(() -> new RuntimeException("Level progress not found"));
    }

    @Override
    public List<LevelProgress> getPassedLevelsByUserId(Long userId) {
        return levelProgressRepository.findByUserIdAndIsPassed(userId, true);
    }

    @Override
    public List<LevelProgress> getUnlockedLevelsByUserId(Long userId) {
        return levelProgressRepository.findByUserIdAndIsUnlocked(userId, true);
    }

    @Override
    public LevelProgress unlockLevel(Long userId, Integer levelNumber) {
        // Check if level exists
        Level level = getLevelByNumber(levelNumber);

        // Check if previous level is passed (if not level 1)
        if (levelNumber > 1) {
            Optional<LevelProgress> previousProgress = levelProgressRepository
                    .findByUserIdAndLevelLevelNumber(userId, levelNumber - 1);
            if (!previousProgress.isPresent() || !previousProgress.get().getIsPassed()) {
                throw new RuntimeException("Previous level must be passed to unlock this level");
            }
        }

        // Get or create level progress
        Optional<LevelProgress> optionalProgress = levelProgressRepository
                .findByUserIdAndLevelId(userId, level.getId());
        LevelProgress progress;

        if (optionalProgress.isPresent()) {
            progress = optionalProgress.get();
        } else {
            User user = userRepository.findById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found"));
            progress = new LevelProgress();
            progress.setUser(user);
            progress.setLevel(level);
            progress.setIsUnlocked(false);
            progress.setIsPassed(false);
            progress.setBestScore(0);
            progress.setBestTime(0);
            progress.setAttemptCount(0);
            Date now = new Date();
            progress.setCreateTime(now);
        }

        // Unlock the level
        progress.setIsUnlocked(true);
        progress.setUpdateTime(new Date());
        return levelProgressRepository.save(progress);
    }

    @Override
    public LevelProgress updateLevelProgress(Long userId, Integer levelNumber, Integer score, Integer time) {
        // Get level
        Level level = getLevelByNumber(levelNumber);

        // Get or create level progress
        Optional<LevelProgress> optionalProgress = levelProgressRepository
                .findByUserIdAndLevelId(userId, level.getId());
        LevelProgress progress;

        if (optionalProgress.isPresent()) {
            progress = optionalProgress.get();
        } else {
            User user = userRepository.findById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found"));
            progress = new LevelProgress();
            progress.setUser(user);
            progress.setLevel(level);
            progress.setIsUnlocked(true); // Auto unlock if user is playing
            progress.setIsPassed(false);
            progress.setBestScore(0);
            progress.setBestTime(0);
            progress.setAttemptCount(0);
            Date now = new Date();
            progress.setCreateTime(now);
        }

        // Update attempt count
        progress.setAttemptCount(progress.getAttemptCount() + 1);

        // Update best score if new score is higher
        if (score > progress.getBestScore()) {
            progress.setBestScore(score);
        }

        // Update best time if new time is better (lower)
        if (time > 0 && (progress.getBestTime() == 0 || time < progress.getBestTime())) {
            progress.setBestTime(time);
        }

        // Mark as passed if not already
        if (!progress.getIsPassed()) {
            progress.setIsPassed(true);
            progress.setPassTime(new Date());
        }

        progress.setUpdateTime(new Date());
        return levelProgressRepository.save(progress);
    }

    // Ranking Methods
    @Override
    public List<Ranking> getGlobalRankingByScore() {
        return rankingRepository.findAllByOrderByTotalScoreDesc();
    }

    @Override
    public List<Ranking> getGlobalRankingByLevels() {
        return rankingRepository.findAllByOrderByTotalLevelsDesc();
    }

    @Override
    public List<Ranking> getGlobalRankingByKills() {
        return rankingRepository.findAllByOrderByTotalKillsDesc();
    }

    @Override
    public List<Ranking> getTop10Ranking() {
        return rankingRepository.findTop10ByOrderByTotalScoreDesc();
    }

    @Override
    public Ranking getRankingByUserId(Long userId) {
        return rankingRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Ranking not found"));
    }

    @Override
    public Ranking updateRanking(Long userId, Integer score, Integer levels, Integer kills) {
        // Get user
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Get or create ranking
        Optional<Ranking> optionalRanking = rankingRepository.findByUserId(userId);
        Ranking ranking;

        if (optionalRanking.isPresent()) {
            ranking = optionalRanking.get();
            // Update totals
            ranking.setTotalScore(ranking.getTotalScore() + score);
            ranking.setTotalLevels(ranking.getTotalLevels() + levels);
            ranking.setTotalKills(ranking.getTotalKills() + kills);
        } else {
            ranking = new Ranking();
            ranking.setUser(user);
            ranking.setTotalScore(score);
            ranking.setTotalLevels(levels);
            ranking.setTotalKills(kills);
            ranking.setRanking(0); // Will be updated later
        }

        ranking.setUpdateTime(new Date());
        rankingRepository.save(ranking);

        // Re-calculate all rankings
        List<Ranking> allRankings = rankingRepository.findAllByOrderByTotalScoreDesc();
        for (int i = 0; i < allRankings.size(); i++) {
            Ranking r = allRankings.get(i);
            r.setRanking(i + 1);
            rankingRepository.save(r);
        }

        // Return the updated ranking
        return rankingRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Ranking not found"));
    }
}
