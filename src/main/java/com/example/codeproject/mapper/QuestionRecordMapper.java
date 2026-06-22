package com.example.codeproject.mapper;

import com.example.codeproject.entity.QuestionRecord;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface QuestionRecordMapper {
    List<QuestionRecord> listAll();
    QuestionRecord getById(Long id);
    int insert(QuestionRecord questionRecord);
    int update(QuestionRecord questionRecord);
    int deleteById(Long id);
}