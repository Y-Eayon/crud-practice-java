package com.ite.crudpracticejavanotepad.mapper;

import com.ite.crudpracticejavanotepad.entity.Note;
import com.ite.crudpracticejavanotepad.query.NoteAddQueryParam;
import com.ite.crudpracticejavanotepad.query.NotePageQueryParam;
import com.ite.crudpracticejavanotepad.query.NoteUpdateQueryParam;
import com.ite.crudpracticejavanotepad.vo.NoteVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.ArrayList;
import java.util.List;

@Mapper
public interface  NoteMapper {
    void addNote(NoteAddQueryParam noteAddQueryParam);
    void deleteByIdAndUserId(@Param("noteId") Long noteId,@Param("userId") Long userId);
    void updateByIdAndUserId(NoteUpdateQueryParam noteUpdateQueryParam);
    NoteVO findByIdAndUserId(@Param("noteId") Long noteId, @Param("userId") Long userId);
    List<NoteVO> findAllByUserId(@Param("userId") Long userId);
    List<NoteVO> findPageByUserId(NotePageQueryParam notePageQueryParam);
    Long countNoteByUserId(@Param("userId")Long userId);
}
