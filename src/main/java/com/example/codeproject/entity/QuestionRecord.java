package com.example.codeproject.entity;

import lombok.Data;
import java.time.LocalDateTime;

    @Data
    public class QuestionRecord {
        private Long id;
        private Long userId;
        private Long docId;
        private String question;
        private String answer;
        private LocalDateTime createTime;
    }
