package com.example.codeproject.mapper;

import com.example.codeproject.entity.Document;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;
import java.util.List;

public interface DocumentMapper {

    @Select("select * from document")
    List<Document> selectAll();

    @Select("select * from document where id = #{id}")
    Document selectById(Long id);

    // 正确：拆分@Insert + @Options实现主键回填
    @Insert("insert into document(user_id,file_name,file_path) values(#{userId},#{fileName},#{filePath})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Document document);

    @Delete("delete from document where id = #{id}")
    void deleteById(Long id);
}