package com.ite.crudpracticejavanotepad.service.Impl;

import com.ite.crudpracticejavanotepad.dto.NoteUpdateDTO;
import com.ite.crudpracticejavanotepad.exception.BusinessException;
import com.ite.crudpracticejavanotepad.mapper.NoteMapper;
import com.ite.crudpracticejavanotepad.dto.NoteAddDTO;
import com.ite.crudpracticejavanotepad.dto.NotePageDTO;
import com.ite.crudpracticejavanotepad.query.NoteAddQueryParam;
import com.ite.crudpracticejavanotepad.query.NotePageQueryParam;
import com.ite.crudpracticejavanotepad.query.NoteUpdateQueryParam;
import com.ite.crudpracticejavanotepad.service.NoteService;
import com.ite.crudpracticejavanotepad.vo.NoteVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NoteServiceImpl implements NoteService {

    @Autowired
    NoteMapper noteMapper;

    //添加
    @Override
    public void addNote(NoteAddDTO noteDTO, Long userId) {

        NoteAddQueryParam noteAddQueryParam = new NoteAddQueryParam(
                noteDTO.getName(),
                LocalDateTime.now(),
                LocalDateTime.now(),
                noteDTO.getContent(),
                userId
        );

        noteMapper.addNote(noteAddQueryParam);

    }

    //删除
    @Override
    public void deleteNote(Long noteId,Long userId) {

        NoteVO byIdAndUserId = noteMapper.findByIdAndUserId(noteId, userId);

        if(byIdAndUserId==null){
            throw new BusinessException("笔记不存在");
        }

        noteMapper.deleteByIdAndUserId(noteId,userId);

    }

    //修改
    @Override
    public void changeNote(NoteUpdateDTO noteUpdateDTO, Long userId) {

        NoteVO byIdAndUserId = noteMapper.findByIdAndUserId(noteUpdateDTO.getId(), userId);
        if(byIdAndUserId==null){
            throw new BusinessException("笔记不存在");
        }

        NoteUpdateQueryParam noteUpdateQueryParam = new NoteUpdateQueryParam(
                noteUpdateDTO.getId(),
                noteUpdateDTO.getName(),
                LocalDateTime.now(),
                noteUpdateDTO.getContent(),
                userId
        );

        noteMapper.updateByIdAndUserId(noteUpdateQueryParam);

    }

    //查询
    @Override
    public NoteVO searchNote(Long noteId,Long userId) {

        NoteVO note = noteMapper.findByIdAndUserId(noteId,userId);

        if(note==null){
            throw new BusinessException("笔记不存在");
        }

        return note;
    }

    //查询所有
    @Override
    public List<NoteVO> searchAllNotes(Long userId) {
        return noteMapper.findAllByUserId(userId);
    }

    //分页查询
    @Override
    public List<NoteVO> searchByPage(NotePageDTO notePageDTO, Long userId) {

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



        NotePageQueryParam notePageQueryParam = new NotePageQueryParam();

        notePageQueryParam.setUserId(userId);
        notePageQueryParam.setOffset(notePageDTO.getPageNum()-1);
        notePageQueryParam.setPageSize(notePageDTO.getPageSize());




        return noteMapper.findPageByUserId(notePageQueryParam);
    }
}
