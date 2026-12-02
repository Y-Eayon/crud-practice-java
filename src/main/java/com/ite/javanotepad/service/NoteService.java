package com.ite.javanotepad.service;

import com.ite.javanotepad.dto.NoteAddDTO;
import com.ite.javanotepad.dto.NotePageDTO;
import com.ite.javanotepad.dto.NoteUpdateDTO;
import com.ite.javanotepad.vo.NoteVO;
import com.ite.javanotepad.vo.PageVO;

public interface NoteService {
    void addNote(NoteAddDTO noteDTO, Long userId);
    void deleteNote(Long noteId,Long userId);
    void changeNote(NoteUpdateDTO noteUpdateDTO, Long userId);
    NoteVO searchNote(Long noteId,Long userId);

    PageVO<NoteVO> searchByPage(NotePageDTO notePageDTO, Long userId);
}
