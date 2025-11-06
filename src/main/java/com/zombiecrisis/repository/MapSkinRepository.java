package com.zombiecrisis.repository;

import com.zombiecrisis.entity.MapSkin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MapSkinRepository extends JpaRepository<MapSkin, Long> {
    List<MapSkin> findByIsActive(Boolean isActive);
    List<MapSkin> findByMapTypeAndIsActive(String mapType, Boolean isActive);
}
