package com.example.codeproject.controller;

import com.example.codeproject.entity.QuestionRecord;
import com.example.codeproject.service.QuestionRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
        import java.util.List;

@RestController
@RequestMapping("/api/question")
public class QuestionRecordController {

    @Autowired
    private QuestionRecordService questionRecordService;

    @GetMapping("/list")
    public List<QuestionRecord> list() {
        return questionRecordService.listAll();
    }

    @GetMapping("/{id}")
    public QuestionRecord getById(@PathVariable Long id) {
        return questionRecordService.getById(id);
    }

    @PostMapping
    public void save(@RequestBody QuestionRecord questionRecord) {
        questionRecordService.save(questionRecord);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        questionRecordService.delete(id);
    }
}