package com.ite.crudpracticejavanotepad.service;

import com.ite.crudpracticejavanotepad.dto.NoteAddDTO;
import com.ite.crudpracticejavanotepad.dto.NotePageDTO;
import com.ite.crudpracticejavanotepad.dto.NoteUpdateDTO;
import com.ite.crudpracticejavanotepad.vo.NoteVO;
import com.ite.crudpracticejavanotepad.vo.PageVO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface NoteService {
    void addNote(NoteAddDTO noteDTO, Long userId);
    void deleteNote(Long noteId,Long userId);
    void changeNote(NoteUpdateDTO noteUpdateDTO, Long userId);
    NoteVO searchNote(Long noteId,Long userId);
    List<NoteVO> searchAllNotes(Long userId);

    PageVO<NoteVO> searchByPage(NotePageDTO notePageDTO, Long userId);
}
