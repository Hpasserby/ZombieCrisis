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
@Table(name = "levels")
public class Level {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "level_number", nullable = false, unique = true)
    private Integer levelNumber;

    @Column(nullable = false, length = 50)
    private String name;

    @Column(length = 200)
    private String description;

    @Column(name = "difficulty", nullable = false, length = 10)
    private String difficulty;

    @Column(name = "enemy_count", nullable = false)
    private Integer enemyCount;

    @Column(name = "time_limit")
    private Integer timeLimit;

    @Column(name = "gold_reward", nullable = false, columnDefinition = "int default 0")
    private Integer goldReward;

    @Column(name = "diamond_reward", nullable = false, columnDefinition = "int default 0")
    private Integer diamondReward;

    @Column(name = "exp_reward", nullable = false, columnDefinition = "int default 0")
    private Integer expReward;

    @Column(name = "is_active", nullable = false, columnDefinition = "tinyint(1) default 1")
    private Boolean isActive;

    @Column(name = "create_time", nullable = false)
    private Date createTime;

    @Column(name = "update_time", nullable = false)
    private Date updateTime;
}
