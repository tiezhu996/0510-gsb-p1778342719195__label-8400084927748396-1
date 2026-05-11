package com.demo.service;

import com.demo.pojo.User;

public interface UserService {
    
    boolean register(User user);
    
    User login(String username, String password);
    
    User getProfile(Long id);
    
    boolean updateProfile(User user);
}
