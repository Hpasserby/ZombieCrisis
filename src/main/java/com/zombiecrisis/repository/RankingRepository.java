package com.zombiecrisis.repository;

import com.zombiecrisis.entity.Ranking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RankingRepository extends JpaRepository<Ranking, Long> {
    Optional<Ranking> findByUserId(Long userId);
    List<Ranking> findAllByOrderByTotalScoreDesc();
    List<Ranking> findAllByOrderByTotalLevelsDesc();
    List<Ranking> findAllByOrderByTotalKillsDesc();
    List<Ranking> findTop10ByOrderByTotalScoreDesc();
}
