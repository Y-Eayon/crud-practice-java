package com.ite.crudpracticejavanotepad.pojo;

import java.time.LocalDateTime;

public class Note {
    private Long id;
    private String name;
    private LocalDateTime createTime;
    private LocalDateTime changeTime;
    private String content;

    public Note() {
    }

    public Note(Long id, String name, LocalDateTime crate_time, LocalDateTime change_time, String content) {
        this.id = id;
        this.name = name;
        this.createTime = crate_time;
        this.changeTime = change_time;
        this.content = content;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    @Override
    public String toString() {
        return "Note{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", createTime=" + createTime +
                ", changeTime=" + changeTime +
                ", content='" + content + '\'' +
                '}';
    }
}
