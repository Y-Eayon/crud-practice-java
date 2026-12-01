package com.ite.crudpracticejavanotepad.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NoteUpdateDTO {
    private Long id;
    private String name;
    private String content;
}
