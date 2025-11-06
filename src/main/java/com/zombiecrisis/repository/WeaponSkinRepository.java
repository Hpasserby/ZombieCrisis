package com.zombiecrisis.repository;

import com.zombiecrisis.entity.WeaponSkin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WeaponSkinRepository extends JpaRepository<WeaponSkin, Long> {
    List<WeaponSkin> findByIsActive(Boolean isActive);
    List<WeaponSkin> findByWeaponTypeAndIsActive(String weaponType, Boolean isActive);
}
