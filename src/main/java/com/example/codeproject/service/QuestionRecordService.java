package com.example.codeproject.service;

import com.example.codeproject.entity.QuestionRecord;
import java.util.List;

public interface QuestionRecordService {
    List<QuestionRecord> listAll();
    QuestionRecord getById(Long id);
    void save(QuestionRecord questionRecord);
    void delete(Long id);
}