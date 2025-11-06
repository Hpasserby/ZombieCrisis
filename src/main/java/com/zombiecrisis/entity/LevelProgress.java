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
@Table(name = "level_progress")
public class LevelProgress {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "level_id", nullable = false)
    private Level level;

    @Column(name = "is_unlocked", nullable = false, columnDefinition = "tinyint(1) default 0")
    private Boolean isUnlocked;

    @Column(name = "is_passed", nullable = false, columnDefinition = "tinyint(1) default 0")
    private Boolean isPassed;

    @Column(name = "best_score")
    private Integer bestScore;

    @Column(name = "best_time")
    private Integer bestTime;

    @Column(name = "attempt_count", nullable = false, columnDefinition = "int default 0")
    private Integer attemptCount;

    @Column(name = "pass_time")
    private Date passTime;

    @Column(name = "create_time", nullable = false)
    private Date createTime;

    @Column(name = "update_time", nullable = false)
    private Date updateTime;
}
