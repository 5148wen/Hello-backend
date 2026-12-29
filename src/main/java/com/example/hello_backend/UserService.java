package com.example.hello_backend;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserMapper userMapper;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public User getUserById(Integer id) {
        return userMapper.selectById(id);
    }

    
    public Result<String> register(User user) {
        System.out.println("注册用户：" + user.getName() + "，密码：" + user.getPassword());
        User existUser = userMapper.selectByName(user.getName());
        if (existUser != null) {
            return Result.fail("注册失败：用户名已存在！");
        }

        // 密码加密后存数据库
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userMapper.insertUser(user);

        return Result.success("注册成功！欢迎你，" + user.getName(), null);
    }

    public Result<String> login(User user) {
        User dbUser = userMapper.selectByName(user.getName());
        if (dbUser == null) {
            return Result.fail("登录失败：用户不存在");
        }

        // BCrypt 校验：匹配输入的明文密码和数据库里的加密密码
        if (!passwordEncoder.matches(user.getPassword(), dbUser.getPassword())) {
            return Result.fail("登录失败：密码错误");
        }

        return Result.success("登录成功", "欢迎回来，" + dbUser.getName());
    }
    
}