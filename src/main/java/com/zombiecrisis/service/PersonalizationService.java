package com.zombiecrisis.service;

import com.zombiecrisis.entity.MapSkin;
import com.zombiecrisis.entity.WeaponSkin;

import java.util.List;

public interface PersonalizationService {
    // Weapon Skin Methods
    List<WeaponSkin> getAllActiveWeaponSkins();
    List<WeaponSkin> getWeaponSkinsByType(String weaponType);
    WeaponSkin getWeaponSkinById(Long skinId);
    WeaponSkin createWeaponSkin(WeaponSkin weaponSkin);
    WeaponSkin updateWeaponSkin(WeaponSkin weaponSkin);
    void deleteWeaponSkin(Long skinId);

    // Map Skin Methods
    List<MapSkin> getAllActiveMapSkins();
    List<MapSkin> getMapSkinsByType(String mapType);
    MapSkin getMapSkinById(Long skinId);
    MapSkin createMapSkin(MapSkin mapSkin);
    MapSkin updateMapSkin(MapSkin mapSkin);
    void deleteMapSkin(Long skinId);
}
