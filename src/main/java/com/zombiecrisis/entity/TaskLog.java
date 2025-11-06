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
@Table(name = "task_logs")
public class TaskLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "task_id", nullable = false)
    private Task task;

    @Column(name = "current_progress", nullable = false)
    private Integer currentProgress;

    @Column(name = "is_completed", nullable = false, columnDefinition = "tinyint(1) default 0")
    private Boolean isCompleted;

    @Column(name = "completed_time")
    private Date completedTime;

    @Column(name = "reward_claimed", nullable = false, columnDefinition = "tinyint(1) default 0")
    private Boolean rewardClaimed;

    @Column(name = "create_time", nullable = false)
    private Date createTime;

    @Column(name = "update_time", nullable = false)
    private Date updateTime;
}
