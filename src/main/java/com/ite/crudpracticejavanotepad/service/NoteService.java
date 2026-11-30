package com.ite.crudpracticejavanotepad.service;

import com.ite.crudpracticejavanotepad.pojo.Note;
import com.ite.crudpracticejavanotepad.pojo.NoteDTO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public interface NoteService {
    void addNote(NoteDTO noteDTO,Long userId);
    void deleteNote(Long noteId,Long userId);
    void changeNote(Long noteId,NoteDTO noteDTO,Long userId);
    Note searchNote(Long noteId,Long userId);
    ArrayList<Note> searchAllNotes(Long userId);
}
