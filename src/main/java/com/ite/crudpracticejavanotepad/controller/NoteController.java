package com.ite.crudpracticejavanotepad.controller;


import com.ite.crudpracticejavanotepad.pojo.Note;
import com.ite.crudpracticejavanotepad.pojo.NoteDTO;
import com.ite.crudpracticejavanotepad.pojo.NotePageDTO;
import com.ite.crudpracticejavanotepad.pojo.Result;
import com.ite.crudpracticejavanotepad.service.NoteService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/note")
public class NoteController {

    @Autowired
    NoteService noteService;


    //增加笔记
    @PostMapping
    public Result<Void> addNote(@RequestBody NoteDTO noteDTO, @SessionAttribute("UID") Long userId) {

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
    @PutMapping("/{noteId}")
    public Result<Void> changeNote(@PathVariable Long noteId, @RequestBody NoteDTO noteDTO,@SessionAttribute("UID") Long userId) {

        noteService.changeNote(noteId, noteDTO,userId);
        return Result.success();

    }

    //查询笔记
    @GetMapping("/{noteId}")
    public Result<Note> searchNote(@PathVariable Long noteId,@SessionAttribute("UID") Long userId) {

        return Result.success("查询成功", noteService.searchNote(noteId,userId));

    }

    //查询全部笔记
    @GetMapping("/findAll")
    public Result<ArrayList<Note>> searchAllNotes(@SessionAttribute("UID") Long userId) {
        return Result.success("查询全部笔记成功", noteService.searchAllNotes(userId));
    }

    //根据用户id分页查询
    @GetMapping("/page")
    public Result<List<Note>> searchByPage(NotePageDTO notePageDTO,@SessionAttribute("UID") Long userId){

        return Result.success("查询成功",noteService.searchByPage(notePageDTO,userId));


    }


}
