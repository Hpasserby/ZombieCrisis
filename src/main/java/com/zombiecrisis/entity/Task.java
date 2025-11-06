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
@Table(name = "tasks")
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String name;

    @Column(length = 200)
    private String description;

    @Column(name = "task_type", nullable = false, length = 20)
    private String taskType;

    @Column(name = "target_value", nullable = false)
    private Integer targetValue;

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
