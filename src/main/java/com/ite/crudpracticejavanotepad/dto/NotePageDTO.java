package com.ite.crudpracticejavanotepad.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NotePageDTO {
    private Long pageNum;
    private Long pageSize;
}
