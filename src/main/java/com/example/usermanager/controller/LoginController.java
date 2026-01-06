package com.example.usermanager.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.usermanager.common.R;
import com.example.usermanager.entity.User;
import com.example.usermanager.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class LoginController {

    private final UserService userService;

    public LoginController(UserService userService) {
        this.userService = userService;
    }

    /**
     * 登录
     */
    @PostMapping("/login")
    public R<User> login(@RequestBody User loginUser) {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, loginUser.getUsername());
        wrapper.eq(User::getPassword, loginUser.getPassword());

        User user = userService.getOne(wrapper);
        if (user == null) {
            return R.fail("用户名或密码错误");
        }

        return R.ok(user);
    }
}
