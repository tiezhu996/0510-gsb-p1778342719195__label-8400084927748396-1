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
}
