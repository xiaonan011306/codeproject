package com.example.codeproject.service.impl;

import com.example.codeproject.entity.Document;
import com.example.codeproject.mapper.DocumentMapper;
import com.example.codeproject.service.DocumentService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DocumentServiceImpl implements DocumentService {

    // 这里新增构造方法打印测试语句
    public DocumentServiceImpl(){
        System.out.println("===== DocumentServiceImpl 成功被Spring创建 =====");
    }

    @Resource
    private DocumentMapper documentMapper;

    @Override
    public List<Document> listAll() {
        return documentMapper.selectAll();
    }

    @Override
    public Document getById(Long id) {
        return documentMapper.selectById(id);
    }

    @Override
    public void save(Document document) {
        documentMapper.insert(document);
    }

    @Override
    public void delete(Long id) {
        documentMapper.deleteById(id);
    }
}