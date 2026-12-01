package com.ite.crudpracticejavanotepad.query;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NoteUpdateQueryParam {
    private Long id;
    private String name;
    private LocalDateTime changeTime;
    private String content;
    private Long userId;
}
