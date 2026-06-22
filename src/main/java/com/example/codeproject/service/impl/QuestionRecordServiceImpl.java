package com.example.codeproject.service.impl;

import com.example.codeproject.entity.QuestionRecord;
import com.example.codeproject.mapper.QuestionRecordMapper;
import com.example.codeproject.service.QuestionRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class QuestionRecordServiceImpl implements QuestionRecordService {

    @Autowired
    private QuestionRecordMapper questionRecordMapper;

    @Override
    public List<QuestionRecord> listAll() {
        return questionRecordMapper.listAll();
    }

    @Override
    public QuestionRecord getById(Long id) {
        return questionRecordMapper.getById(id);
    }

    @Override
    public void save(QuestionRecord questionRecord) {
        if (questionRecord.getId() == null) {
            questionRecordMapper.insert(questionRecord);
        } else {
            questionRecordMapper.update(questionRecord);
        }
    }

    @Override
    public void delete(Long id) {
        questionRecordMapper.deleteById(id);
    }
}