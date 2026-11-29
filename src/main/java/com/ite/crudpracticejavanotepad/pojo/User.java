package com.ite.crudpracticejavanotepad.pojo;

import java.time.LocalDateTime;
import java.util.Date;

public class User {
    private Long id;
    private String nickname;
    private String sex;
    private Date birthday;
    private String username;
    private String password;
    private LocalDateTime createTime;
    private LocalDateTime changeTime;

    public User() {
    }

    public User(Long id, String nickname, String sex, Date birthday, String username, String password, LocalDateTime createTime, LocalDateTime changeTime) {
        this.id = id;
        this.nickname = nickname;
        this.sex = sex;
        this.birthday = birthday;
        this.username = username;
        this.password = password;
        this.createTime = createTime;
        this.changeTime = changeTime;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public Date getBirthday() {
        return birthday;
    }

    public void setBirthday(Date birthday) {
        this.birthday = birthday;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    public LocalDateTime getChangeTime() {
        return changeTime;
    }

    public void setChangeTime(LocalDateTime changeTime) {
        this.changeTime = changeTime;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", nickname='" + nickname + '\'' +
                ", sex='" + sex + '\'' +
                ", birthday=" + birthday +
                ", username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", createTime=" + createTime +
                ", changeTime=" + changeTime +
                '}';
    }
}
