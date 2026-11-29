package com.ite.crudpracticejavanotepad.service.Impl;

import com.ite.crudpracticejavanotepad.mapper.NoteMapper;
import com.ite.crudpracticejavanotepad.pojo.Note;
import com.ite.crudpracticejavanotepad.service.NoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;

@Service
public class NoteServiceImpl implements NoteService {

    @Autowired
    NoteMapper noteMapper;

    //添加
    @Override
    public void addNote(Note note) {

        noteMapper.addNote(note.getName(), LocalDateTime.now(), LocalDateTime.now(), note.getContent());

    }

    //删除
    @Override
    public void deleteNote(Long noteId) {

        noteMapper.deleteById(noteId);

    }

    //修改
    @Override
    public void changeNote(Long noteId, Note note) {

        noteMapper.updateById(noteId, note.getName(), LocalDateTime.now(), note.getContent());

    }

    //查询
    @Override
    public Note searchNote(Long noteId) {

        return noteMapper.findById(noteId);
    }

    //查询所有
    @Override
    public ArrayList<Note> searchAllNotes() {
        return noteMapper.findAll();
    }
}
