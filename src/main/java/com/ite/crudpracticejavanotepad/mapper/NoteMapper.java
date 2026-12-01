package com.ite.crudpracticejavanotepad.mapper;

import com.ite.crudpracticejavanotepad.pojo.Note;
import com.ite.crudpracticejavanotepad.pojo.NoteQueryParam;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Mapper
public interface NoteMapper {
    void addNote(Note note);
    void deleteByIdAndUserId(@Param("noteId") Long noteId,@Param("userId") Long userId);
    void updateByIdAndUserId(@Param("note") Note note,@Param("userId") Long userId);
    Note findByIdAndUserId(@Param("noteId") Long noteId,@Param("userId") Long userId);
    ArrayList<Note> findAllByUserId(@Param("userId") Long userId);
    List<Note> findPageByUserId(NoteQueryParam noteQueryParam);
    Long countNoteByUserId(@Param("userId")Long userId);
}
