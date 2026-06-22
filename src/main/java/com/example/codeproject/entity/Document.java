package com.example.codeproject.entity;

import lombok.Data;
import java.time.LocalDateTime;

    @Data
    public class Document {
        private Long id;
        private Long userId;
        private String fileName;
        private String filePath;
        private LocalDateTime uploadTime;
    }
