package com.ite.crudpracticejavanotepad.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class User {
    private Long id;
    private String nickname;
    private String sex;
    private Date birthday;
    private String username;
    private String password;
    private LocalDateTime createTime;
    private LocalDateTime changeTime;
}
