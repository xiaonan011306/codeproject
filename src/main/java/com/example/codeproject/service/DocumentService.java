package com.example.codeproject.service;

import com.example.codeproject.entity.Document;
import java.util.List;

public interface DocumentService {
    List<Document> listAll();
    Document getById(Long id);
    void save(Document document);
    void delete(Long id);
}