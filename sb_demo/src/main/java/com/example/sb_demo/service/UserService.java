package com.example.sb_demo.service;

import com.example.sb_demo.entity.User;
import com.example.sb_demo.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserMapper userMapper;

    // 查询所有用户 - 直接转发
    public List<User> getAllUsers() {
        return userMapper.findAll();
    }

    // 根据ID查询用户 - 直接转发
    public User getUserById(Long id) {
        return userMapper.findById(id);
    }

    // 新增用户 - 直接转发
    public int addUser(User user) {
        return userMapper.insert(user);
    }

    // 更新用户 - 直接转发
    public int updateUser(User user) {
        return userMapper.update(user);
    }

    // 删除用户 - 直接转发
    public int deleteUser(Long id) {
        return userMapper.deleteById(id);
    }
}