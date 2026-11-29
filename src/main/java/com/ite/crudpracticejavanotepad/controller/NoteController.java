package com.ite.crudpracticejavanotepad.controller;


import com.ite.crudpracticejavanotepad.pojo.Note;
import com.ite.crudpracticejavanotepad.pojo.Result;
import com.ite.crudpracticejavanotepad.service.NoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/note")
public class NoteController {

    @Autowired
    NoteService noteService;


    //增加笔记
    @PostMapping
    public Result<Void> addNote(@RequestBody Note note) {

        System.out.println(note.getName());
        System.out.println("1");
        noteService.addNote(note);

        return Result.success();

    }

    //删除笔记
    @DeleteMapping("/{noteId}")
    public Result<Void> deleteNote(@PathVariable Long noteId) {

        noteService.deleteNote(noteId);
        return Result.success();

    }

    //修改笔记
    @PutMapping("/{noteId}")
    public Result<Void> changeNote(@PathVariable Long noteId, @RequestBody Note note) {

        noteService.changeNote(noteId, note);
        return Result.success();

    }

    //查询笔记
    @GetMapping("/{noteId}")
    public Result<Note> searchNote(@PathVariable Long noteId) {

        return Result.success("查询成功", noteService.searchNote(noteId));

    }

    //查询全部笔记
    @GetMapping("/findAll")
    public Result<ArrayList<Note>> searchAllNotes() {

        return Result.success("查询全部笔记成功", noteService.searchAllNotes());
    }
}
