package com.ite.crudpracticejavanotepad.controller;


import com.ite.crudpracticejavanotepad.dto.NoteAddDTO;
import com.ite.crudpracticejavanotepad.dto.NotePageDTO;
import com.ite.crudpracticejavanotepad.common.Result;
import com.ite.crudpracticejavanotepad.dto.NoteUpdateDTO;
import com.ite.crudpracticejavanotepad.service.NoteService;
import com.ite.crudpracticejavanotepad.vo.NoteVO;
import com.ite.crudpracticejavanotepad.vo.PageVO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/note")
@RequiredArgsConstructor
public class NoteController {

    private final NoteService noteService;


    //增加笔记
    @PostMapping
    public Result<Void> addNote(@RequestBody NoteAddDTO noteDTO, @SessionAttribute("UID") Long userId) {

        noteService.addNote(noteDTO,userId);

        return Result.success();

    }

    //删除笔记
    @DeleteMapping("/{noteId}")
    public Result<Void> deleteNote(@PathVariable Long noteId,@SessionAttribute("UID") Long userId) {

        noteService.deleteNote(noteId,userId);
        return Result.success();

    }

    //修改笔记
    @PutMapping
    public Result<Void> changeNote(@RequestBody NoteUpdateDTO noteUpdateDTO, @SessionAttribute("UID") Long userId) {

        noteService.changeNote(noteUpdateDTO,userId);
        return Result.success();

    }

    //查询笔记
    @GetMapping("/{noteId}")
    public Result<NoteVO> searchNote(@PathVariable Long noteId,@SessionAttribute("UID") Long userId) {

        return Result.success("查询成功", noteService.searchNote(noteId,userId));

    }

    //查询全部笔记
    @GetMapping("/findAll")
    public Result<List<NoteVO>> searchAllNotes(@SessionAttribute("UID") Long userId) {
        return Result.success("查询全部笔记成功", noteService.searchAllNotes(userId));
    }

    //根据用户id分页查询
    @GetMapping("/page")
    public Result<PageVO<NoteVO>> searchByPage(NotePageDTO notePageDTO, @SessionAttribute("UID") Long userId){

        return Result.success("查询成功",noteService.searchByPage(notePageDTO,userId));


    }


}
