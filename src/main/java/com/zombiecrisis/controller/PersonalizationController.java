package com.zombiecrisis.controller;

import com.zombiecrisis.entity.MapSkin;
import com.zombiecrisis.entity.WeaponSkin;
import com.zombiecrisis.service.PersonalizationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/personalization")
public class PersonalizationController {

    @Autowired
    private PersonalizationService personalizationService;

    // Weapon Skin Endpoints
    @GetMapping("/weapon-skins")
    public ResponseEntity<List<WeaponSkin>> getAllActiveWeaponSkins() {
        List<WeaponSkin> weaponSkins = personalizationService.getAllActiveWeaponSkins();
        return new ResponseEntity<>(weaponSkins, HttpStatus.OK);
    }

    @GetMapping("/weapon-skins/type/{type}")
    public ResponseEntity<List<WeaponSkin>> getWeaponSkinsByType(@PathVariable String type) {
        List<WeaponSkin> weaponSkins = personalizationService.getWeaponSkinsByType(type);
        return new ResponseEntity<>(weaponSkins, HttpStatus.OK);
    }

    @GetMapping("/weapon-skins/{id}")
    public ResponseEntity<WeaponSkin> getWeaponSkinById(@PathVariable Long id) {
        try {
            WeaponSkin weaponSkin = personalizationService.getWeaponSkinById(id);
            return new ResponseEntity<>(weaponSkin, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping("/weapon-skins")
    public ResponseEntity<WeaponSkin> createWeaponSkin(@RequestBody WeaponSkin weaponSkin) {
        try {
            WeaponSkin createdSkin = personalizationService.createWeaponSkin(weaponSkin);
            return new ResponseEntity<>(createdSkin, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/weapon-skins")
    public ResponseEntity<WeaponSkin> updateWeaponSkin(@RequestBody WeaponSkin weaponSkin) {
        try {
            WeaponSkin updatedSkin = personalizationService.updateWeaponSkin(weaponSkin);
            return new ResponseEntity<>(updatedSkin, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/weapon-skins/{id}")
    public ResponseEntity<Void> deleteWeaponSkin(@PathVariable Long id) {
        try {
            personalizationService.deleteWeaponSkin(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    // Map Skin Endpoints
    @GetMapping("/map-skins")
    public ResponseEntity<List<MapSkin>> getAllActiveMapSkins() {
        List<MapSkin> mapSkins = personalizationService.getAllActiveMapSkins();
        return new ResponseEntity<>(mapSkins, HttpStatus.OK);
    }

    @GetMapping("/map-skins/type/{type}")
    public ResponseEntity<List<MapSkin>> getMapSkinsByType(@PathVariable String type) {
        List<MapSkin> mapSkins = personalizationService.getMapSkinsByType(type);
        return new ResponseEntity<>(mapSkins, HttpStatus.OK);
    }

    @GetMapping("/map-skins/{id}")
    public ResponseEntity<MapSkin> getMapSkinById(@PathVariable Long id) {
        try {
            MapSkin mapSkin = personalizationService.getMapSkinById(id);
            return new ResponseEntity<>(mapSkin, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping("/map-skins")
    public ResponseEntity<MapSkin> createMapSkin(@RequestBody MapSkin mapSkin) {
        try {
            MapSkin createdSkin = personalizationService.createMapSkin(mapSkin);
            return new ResponseEntity<>(createdSkin, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/map-skins")
    public ResponseEntity<MapSkin> updateMapSkin(@RequestBody MapSkin mapSkin) {
        try {
            MapSkin updatedSkin = personalizationService.updateMapSkin(mapSkin);
            return new ResponseEntity<>(updatedSkin, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/map-skins/{id}")
    public ResponseEntity<Void> deleteMapSkin(@PathVariable Long id) {
        try {
            personalizationService.deleteMapSkin(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
}
