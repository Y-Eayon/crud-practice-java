package com.ite.crudpracticejavanotepad.mapper;

import com.ite.crudpracticejavanotepad.pojo.Note;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;
import java.util.ArrayList;

@Mapper
public interface NoteMapper {
    void addNote(String noteName, LocalDateTime createTime,LocalDateTime changeTime, String content);
    void deleteById(Long noteId);
    void updateById(Long noteId,String noteName,LocalDateTime changeTime,String content);
    Note findById(Long noteId);
    ArrayList<Note> findAll();
}
