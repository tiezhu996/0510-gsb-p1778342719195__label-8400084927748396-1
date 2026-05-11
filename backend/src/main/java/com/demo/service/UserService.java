package com.demo.service;

import com.demo.pojo.User;

public interface UserService {
    
    /**
     * 用户注册
     */
    boolean register(User user);
    
    /**
     * 用户登录
     */
    User login(String username, String password);
    
    /**
     * 根据ID获取用户信息
     */
    User getUserById(Long id);
    
    /**
     * 更新用户信息
     */
    boolean updateUser(User user);
}
