package com.demo.mapper;

import com.demo.pojo.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface UserMapper {
    
    @Select("SELECT * FROM user WHERE username = #{username}")
    User findByUsername(String username);
    
    @Select("SELECT * FROM user WHERE id = #{id}")
    User findById(Long id);
    
    @Insert("INSERT INTO user (username, password, nickname, email, phone) VALUES (#{username}, #{password}, #{nickname}, #{email}, #{phone})")
    int insert(User user);
    
    @Update("UPDATE user SET nickname = #{nickname}, email = #{email}, phone = #{phone} WHERE id = #{id}")
    int update(User user);
}
