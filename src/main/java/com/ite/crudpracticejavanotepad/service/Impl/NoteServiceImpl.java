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
import com.ite.crudpracticejavanotepad.vo.PageVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class NoteServiceImpl implements NoteService {

    private final NoteMapper noteMapper;

    //添加
    @Override
    public void addNote(NoteAddDTO noteDTO, Long userId) {

        //非空判断
        if (noteDTO.getName() == null || noteDTO.getContent() == null) {
            throw new BusinessException("名称或内容不能为null");
        }


        NoteAddQueryParam noteAddQueryParam = new NoteAddQueryParam(
                noteDTO.getName(),
                LocalDateTime.now(),
                LocalDateTime.now(),
                noteDTO.getContent(),
                userId
        );


        int i = noteMapper.addNote(noteAddQueryParam);

        //插入成功与否判断，并不是参数正确就一定能插入可能会有数据库层面的原因导致插入失败，因此再做一层校验判断

        if (i == 0) {
            throw new BusinessException("插入失败");
        }
        log.info("添加笔记成功！noteName={},createTime={},userId={}",
                noteAddQueryParam.getName(),
                noteAddQueryParam.getCreateTime(),
                noteAddQueryParam.getUserId());

    }

    //删除
    @Override
    public void deleteNote(Long noteId, Long userId) {
        if (noteId <= 0) {
            throw new BusinessException("id格式不合法");
        }

        int i = noteMapper.deleteByIdAndUserId(noteId, userId);


        if (i == 0) {
            /*为0代表删除影响的行数为0，但为了颗粒度的精细可以进行一次sql判断是否是因为不存在的id
             * 但是意识到如果有恶意攻击则会是两倍攻击强度且泄露信息，则最终选择统一返回*/
            throw new BusinessException("笔记不存在或无权限删除");
        }

        log.info("删除笔记成功，noteId={},userId={}",
                noteId, userId);

    }

    //修改
    @Override
    public void changeNote(NoteUpdateDTO noteUpdateDTO, Long userId) {

        //非空判断
        if (noteUpdateDTO.getId() == null ||
                noteUpdateDTO.getName() == null ||
                noteUpdateDTO.getContent() == null) {
            throw new BusinessException("参数错误");
        }

        NoteUpdateQueryParam noteUpdateQueryParam = new NoteUpdateQueryParam(
                noteUpdateDTO.getId(),
                noteUpdateDTO.getName(),
                LocalDateTime.now(),
                noteUpdateDTO.getContent(),
                userId
        );

        int i = noteMapper.updateByIdAndUserId(noteUpdateQueryParam);

        if (i == 0) {
            /*
             *
             * 了解到一个机制，如果修改的内容和原本的数据完全一致是不会进行修改的
             * 会导致返回0，表示影响了0行数据
             * 但这样返回修改失败也不符合业务逻辑
             * 于是可以借助修改时间的字段的更新导致每次更新必定会进行修改
             * 所以此时如果返回0则是真正的修改失败
             *
             * */

            throw new BusinessException("修改失败或笔记不存在");

        }
        log.info("修改笔记成功,noteId={},noteName={},changeTime={},userId={}",
                noteUpdateQueryParam.getId(),
                noteUpdateQueryParam.getName(),
                noteUpdateQueryParam.getChangeTime(),
                noteUpdateQueryParam.getUserId());

    }

    //查询
    @Override
    public NoteVO searchNote(Long noteId, Long userId) {

        if (noteId <= 0) {
            throw new BusinessException("id格式不合法");
        }

        NoteVO note = noteMapper.findByIdAndUserId(noteId, userId);

        if (note == null) {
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
    public PageVO<NoteVO> searchByPage(NotePageDTO notePageDTO, Long userId) {

        PageVO<NoteVO> pageVO = new PageVO<>();

        //先进行判空
        if (notePageDTO.getPageSize() == null || notePageDTO.getPageNum() == null) {
            throw new BusinessException("参数错误");
        }

        Long pageNum = notePageDTO.getPageNum();
        Long pageSize = notePageDTO.getPageSize();

        if(pageNum<1){
            throw new BusinessException("页码不存在");
        }
        if(pageSize<1||pageSize>100){
            throw new BusinessException("页面条数不在有效范围,需在1-100");
        }

        //页码合法校验
        Long total = noteMapper.countNoteByUserId(userId);
        long l = (total + pageSize - 1) / pageSize;

        if (pageNum > l) {

            if(total==0&&pageNum==1) {

                //代表没有笔记，直接返回空数组，不必再调用sql少走一次
                return new PageVO<>(0L, 0L, 0L, 0L, new ArrayList<>());

            }else throw new BusinessException("页码不存在");
        }


        NotePageQueryParam notePageQueryParam = new NotePageQueryParam();

        notePageQueryParam.setUserId(userId);
        notePageQueryParam.setOffset((pageNum - 1) * pageSize);
        notePageQueryParam.setPageSize(pageSize);

        pageVO.setTotal(total);
        pageVO.setPageNum(pageNum);
        pageVO.setPageSize(pageSize);
        pageVO.setTotalPageNum(l);
        pageVO.setList(noteMapper.findPageByUserId(notePageQueryParam));

        return pageVO;
    }
}
