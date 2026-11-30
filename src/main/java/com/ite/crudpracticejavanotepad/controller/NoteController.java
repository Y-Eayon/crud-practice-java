package com.ite.crudpracticejavanotepad.controller;


import com.ite.crudpracticejavanotepad.pojo.Note;
import com.ite.crudpracticejavanotepad.pojo.NoteDTO;
import com.ite.crudpracticejavanotepad.pojo.Result;
import com.ite.crudpracticejavanotepad.service.NoteService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/note")
public class NoteController {

    @Autowired
    NoteService noteService;


    //增加笔记
    @PostMapping
    public Result<Void> addNote(@RequestBody NoteDTO noteDTO, HttpSession session) {

        Long userId =(Long) session.getAttribute("UID");
        noteService.addNote(noteDTO,userId);

        return Result.success();

    }

    //删除笔记
    @DeleteMapping("/{noteId}")
    public Result<Void> deleteNote(@PathVariable Long noteId,HttpSession session) {

        Long userId =(Long) session.getAttribute("UID");
        noteService.deleteNote(noteId,userId);
        return Result.success();

    }

    //修改笔记
    @PutMapping("/{noteId}")
    public Result<Void> changeNote(@PathVariable Long noteId, @RequestBody NoteDTO noteDTO,HttpSession session) {

        Long userId =(Long) session.getAttribute("UID");
        noteService.changeNote(noteId, noteDTO,userId);
        return Result.success();

    }

    //查询笔记
    @GetMapping("/{noteId}")
    public Result<Note> searchNote(@PathVariable Long noteId,HttpSession session) {

        return Result.success("查询成功", noteService.searchNote(noteId,(Long)session.getAttribute("UID")));

    }

    //查询全部笔记
    @GetMapping("/findAll")
    public Result<ArrayList<Note>> searchAllNotes(HttpSession session) {
        Long userId =(Long) session.getAttribute("UID");
        return Result.success("查询全部笔记成功", noteService.searchAllNotes(userId));
    }
}
