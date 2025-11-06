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
@Table(name = "rankings")
public class Ranking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "total_score", nullable = false, columnDefinition = "int default 0")
    private Integer totalScore;

    @Column(name = "total_levels", nullable = false, columnDefinition = "int default 0")
    private Integer totalLevels;

    @Column(name = "total_kills", nullable = false, columnDefinition = "int default 0")
    private Integer totalKills;

    @Column(name = "ranking", nullable = false, columnDefinition = "int default 0")
    private Integer ranking;

    @Column(name = "update_time", nullable = false)
    private Date updateTime;
}
