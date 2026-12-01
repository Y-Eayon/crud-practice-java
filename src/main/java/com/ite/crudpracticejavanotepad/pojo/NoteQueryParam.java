package com.ite.crudpracticejavanotepad.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


//用于给mapper层传参数的封装
@Data
@NoArgsConstructor
@AllArgsConstructor
public class NoteQueryParam {
    private Long userId;
    private Integer offset;
    private Integer pageSize;
}
