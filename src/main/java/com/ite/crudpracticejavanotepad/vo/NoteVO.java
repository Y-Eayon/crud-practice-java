package com.ite.crudpracticejavanotepad.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NoteVO {
    private Long id;
    private String name;
    private LocalDateTime createTime;
    private LocalDateTime changeTime;
    private String content;
}
