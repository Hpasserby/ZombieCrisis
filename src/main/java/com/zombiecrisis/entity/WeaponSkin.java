package com.zombiecrisis.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import javax.persistence.*;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "weapon_skins")
public class WeaponSkin {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String name;

    @Column(length = 200)
    private String description;

    @Column(name = "weapon_type", nullable = false, length = 20)
    private String weaponType;

    @Column(name = "skin_url", nullable = false, length = 200)
    private String skinUrl;

    @Column(name = "price_gold")
    private Integer priceGold;

    @Column(name = "price_diamonds")
    private Integer priceDiamonds;

    @Column(name = "obtain_method", nullable = false, length = 50)
    private String obtainMethod;

    @Column(name = "is_active", nullable = false, columnDefinition = "tinyint(1) default 1")
    private Boolean isActive;

    @Column(name = "create_time", nullable = false)
    private Date createTime;

    @Column(name = "update_time", nullable = false)
    private Date updateTime;
}
