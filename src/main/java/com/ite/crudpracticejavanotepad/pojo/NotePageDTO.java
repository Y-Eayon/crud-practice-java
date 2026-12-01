package com.ite.crudpracticejavanotepad.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NotePageDTO {
    private Integer pageNum;
    private Integer pageSize;
}
