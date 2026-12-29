package com.example.hello_backend;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class HelloController {

    @Autowired
    private UserService userService;

    @GetMapping("/user/{id}")
    public Result<User> getUserInfo(@PathVariable Integer id) {
        User user = userService.getUserById(id);
        if (user == null) {
            return Result.fail("查无此人！");
        }
        return Result.success(user);
    }

    @PostMapping("/user/register")
    public Result<String> register(@Valid @RequestBody User user) {
        return userService.register(user);
    }

    @PostMapping("/user/login")
    public Result<String> login(@Valid @RequestBody User user) {
        return userService.login(user);
    }
}