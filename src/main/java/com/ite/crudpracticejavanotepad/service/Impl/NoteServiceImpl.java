package com.ite.crudpracticejavanotepad.service.Impl;

import com.ite.crudpracticejavanotepad.exception.BusinessException;
import com.ite.crudpracticejavanotepad.mapper.NoteMapper;
import com.ite.crudpracticejavanotepad.pojo.Note;
import com.ite.crudpracticejavanotepad.pojo.NoteDTO;
import com.ite.crudpracticejavanotepad.pojo.NotePageDTO;
import com.ite.crudpracticejavanotepad.pojo.NoteQueryParam;
import com.ite.crudpracticejavanotepad.service.NoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class NoteServiceImpl implements NoteService {

    @Autowired
    NoteMapper noteMapper;

    //添加
    @Override
    public void addNote(NoteDTO noteDTO,Long userId) {

        Note note = new Note();
        note.setName(noteDTO.getName());
        note.setCreateTime(LocalDateTime.now());
        note.setChangeTime(LocalDateTime.now());
        note.setContent(noteDTO.getContent());
        note.setUserId(userId);

        noteMapper.addNote(note);

    }

    //删除
    @Override
    public void deleteNote(Long noteId,Long userId) {

        Note byIdAndUserId = noteMapper.findByIdAndUserId(noteId, userId);

        if(byIdAndUserId==null){
            throw new BusinessException("笔记不存在");
        }

        noteMapper.deleteByIdAndUserId(noteId,userId);

    }

    //修改
    @Override
    public void changeNote(Long noteId, NoteDTO noteDTO,Long userId) {

        Note byIdAndUserId = noteMapper.findByIdAndUserId(noteId, userId);
        if(byIdAndUserId==null){
            throw new BusinessException("笔记不存在");
        }

        Note note = new Note();
        note.setId(noteId);
        note.setName(noteDTO.getName());
        note.setChangeTime(LocalDateTime.now());
        note.setContent(noteDTO.getContent());

        noteMapper.updateByIdAndUserId(note,userId);

    }

    //查询
    @Override
    public Note searchNote(Long noteId,Long userId) {

        Note note = noteMapper.findByIdAndUserId(noteId,userId);

        if(note==null){
            throw new BusinessException("笔记不存在");
        }

        return note;
    }

    //查询所有
    @Override
    public ArrayList<Note> searchAllNotes(Long userId) {
        return noteMapper.findAllByUserId(userId);
    }

    //分页查询
    @Override
    public List<Note> searchByPage(NotePageDTO notePageDTO, Long userId) {

        //先进行判空
        if(notePageDTO.getPageSize()==null||notePageDTO.getPageNum()==null){
            throw new BusinessException("参数错误");
        }
        //页码合法校验
        Long total = noteMapper.countNoteByUserId(userId);
        long l = (total + notePageDTO.getPageSize() - 1) / notePageDTO.getPageSize();

        if(notePageDTO.getPageNum()>l){
            throw new BusinessException("页码不存在");
        }



        NoteQueryParam noteQueryParam = new NoteQueryParam();

        noteQueryParam.setUserId(userId);
        noteQueryParam.setOffset(notePageDTO.getPageNum()-1);
        noteQueryParam.setPageSize(notePageDTO.getPageSize());




        return noteMapper.findPageByUserId(noteQueryParam);
    }
}
