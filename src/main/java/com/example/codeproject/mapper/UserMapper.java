package com.example.codeproject.mapper;

import com.example.codeproject.entity.User;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

    @Mapper
    public interface UserMapper {

        //查询用户
        List<User> listAll();

        // 根据ID查询单个用户
        User getById(Long id);

        // 新增用户
        int insert(User user);

        // 更新用户
        int update(User user);

        // 根据ID删除用户
        int deleteById(Long id);
    }
