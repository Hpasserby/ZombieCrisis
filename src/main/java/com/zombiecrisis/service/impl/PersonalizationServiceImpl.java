package com.zombiecrisis.service.impl;

import com.zombiecrisis.entity.MapSkin;
import com.zombiecrisis.entity.WeaponSkin;
import com.zombiecrisis.repository.MapSkinRepository;
import com.zombiecrisis.repository.WeaponSkinRepository;
import com.zombiecrisis.service.PersonalizationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class PersonalizationServiceImpl implements PersonalizationService {

    @Autowired
    private WeaponSkinRepository weaponSkinRepository;

    @Autowired
    private MapSkinRepository mapSkinRepository;

    // Weapon Skin Methods
    @Override
    public List<WeaponSkin> getAllActiveWeaponSkins() {
        return weaponSkinRepository.findByIsActive(true);
    }

    @Override
    public List<WeaponSkin> getWeaponSkinsByType(String weaponType) {
        return weaponSkinRepository.findByWeaponTypeAndIsActive(weaponType, true);
    }

    @Override
    public WeaponSkin getWeaponSkinById(Long skinId) {
        return weaponSkinRepository.findById(skinId)
                .orElseThrow(() -> new RuntimeException("Weapon skin not found"));
    }

    @Override
    public WeaponSkin createWeaponSkin(WeaponSkin weaponSkin) {
        Date now = new Date();
        weaponSkin.setCreateTime(now);
        weaponSkin.setUpdateTime(now);
        weaponSkin.setIsActive(true);
        return weaponSkinRepository.save(weaponSkin);
    }

    @Override
    public WeaponSkin updateWeaponSkin(WeaponSkin weaponSkin) {
        Optional<WeaponSkin> optionalSkin = weaponSkinRepository.findById(weaponSkin.getId());
        if (!optionalSkin.isPresent()) {
            throw new RuntimeException("Weapon skin not found");
        }

        WeaponSkin existingSkin = optionalSkin.get();
        existingSkin.setName(weaponSkin.getName());
        existingSkin.setDescription(weaponSkin.getDescription());
        existingSkin.setWeaponType(weaponSkin.getWeaponType());
        existingSkin.setSkinUrl(weaponSkin.getSkinUrl());
        existingSkin.setPriceGold(weaponSkin.getPriceGold());
        existingSkin.setPriceDiamonds(weaponSkin.getPriceDiamonds());
        existingSkin.setObtainMethod(weaponSkin.getObtainMethod());
        existingSkin.setIsActive(weaponSkin.getIsActive());
        existingSkin.setUpdateTime(new Date());

        return weaponSkinRepository.save(existingSkin);
    }

    @Override
    public void deleteWeaponSkin(Long skinId) {
        weaponSkinRepository.deleteById(skinId);
    }

    // Map Skin Methods
    @Override
    public List<MapSkin> getAllActiveMapSkins() {
        return mapSkinRepository.findByIsActive(true);
    }

    @Override
    public List<MapSkin> getMapSkinsByType(String mapType) {
        return mapSkinRepository.findByMapTypeAndIsActive(mapType, true);
    }

    @Override
    public MapSkin getMapSkinById(Long skinId) {
        return mapSkinRepository.findById(skinId)
                .orElseThrow(() -> new RuntimeException("Map skin not found"));
    }

    @Override
    public MapSkin createMapSkin(MapSkin mapSkin) {
        Date now = new Date();
        mapSkin.setCreateTime(now);
        mapSkin.setUpdateTime(now);
        mapSkin.setIsActive(true);
        return mapSkinRepository.save(mapSkin);
    }

    @Override
    public MapSkin updateMapSkin(MapSkin mapSkin) {
        Optional<MapSkin> optionalSkin = mapSkinRepository.findById(mapSkin.getId());
        if (!optionalSkin.isPresent()) {
            throw new RuntimeException("Map skin not found");
        }

        MapSkin existingSkin = optionalSkin.get();
        existingSkin.setName(mapSkin.getName());
        existingSkin.setDescription(mapSkin.getDescription());
        existingSkin.setMapType(mapSkin.getMapType());
        existingSkin.setSkinUrl(mapSkin.getSkinUrl());
        existingSkin.setPriceGold(mapSkin.getPriceGold());
        existingSkin.setPriceDiamonds(mapSkin.getPriceDiamonds());
        existingSkin.setObtainMethod(mapSkin.getObtainMethod());
        existingSkin.setIsActive(mapSkin.getIsActive());
        existingSkin.setUpdateTime(new Date());

        return mapSkinRepository.save(existingSkin);
    }

    @Override
    public void deleteMapSkin(Long skinId) {
        mapSkinRepository.deleteById(skinId);
    }
}
