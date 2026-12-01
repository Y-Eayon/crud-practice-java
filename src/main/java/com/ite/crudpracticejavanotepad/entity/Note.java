package com.ite.crudpracticejavanotepad.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Note {
    private Long id;
    private String name;
    private LocalDateTime createTime;
    private LocalDateTime changeTime;
    private String content;
    private Long userId;
}
