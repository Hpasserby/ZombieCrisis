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
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, length = 50)
    private String username;

    @Column(nullable = false, length = 100)
    private String password;

    @Column(unique = true, nullable = false, length = 100)
    private String email;

    @Column(length = 15)
    private String phone;

    @Column(nullable = false, columnDefinition = "tinyint(1) default 0")
    private Boolean activated;

    @Column(name = "activation_code", length = 64)
    private String activationCode;

    @Column(name = "create_time", nullable = false)
    private Date createTime;

    @Column(name = "update_time", nullable = false)
    private Date updateTime;

    @Column(name = "last_login_time")
    private Date lastLoginTime;

    @Column(name = "login_count", nullable = false, columnDefinition = "int default 0")
    private Integer loginCount;

    @Column(name = "avatar_url", length = 200)
    private String avatarUrl;

    @Column(name = "nickname", length = 50)
    private String nickname;

    @Column(name = "gold", nullable = false, columnDefinition = "int default 0")
    private Integer gold;

    @Column(name = "diamonds", nullable = false, columnDefinition = "int default 0")
    private Integer diamonds;
}
