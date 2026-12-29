package com.example.hello_backend;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper {
    @Select("SELECT * FROM user WHERE id = #{id}")
    User selectById(Integer id);
     @Select("SELECT * FROM user WHERE name = #{name}")
    User selectByName(String name);
@Insert("INSERT INTO user (name, password, age) VALUES (#{name}, #{password}, #{age})")
    int insertUser(User user);
}