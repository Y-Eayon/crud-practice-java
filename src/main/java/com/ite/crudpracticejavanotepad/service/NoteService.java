package com.ite.crudpracticejavanotepad.service;

import com.ite.crudpracticejavanotepad.pojo.Note;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public interface NoteService {
    void addNote(Note note);
    void deleteNote(Long noteId);
    void changeNote(Long noteId,Note note);
    Note searchNote(Long noteId);
    ArrayList<Note> searchAllNotes();
}
