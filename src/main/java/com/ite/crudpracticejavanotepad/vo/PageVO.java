package com.ite.crudpracticejavanotepad.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;


//主要用于向前端传输必要渲染数据，例如所在页，总页数等
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PageVO<NoteVO> {
    //笔记总数
    private Long total;
    //笔记每页数
    private Long pageSize;
    //笔记总页数
    private Long totalPageNum;
    //笔记所在页数
    private Long pageNum;
    //笔记列表
    private List<NoteVO> list;

}
