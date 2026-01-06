package com.example.usermanager.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.usermanager.common.R;
import com.example.usermanager.entity.User;
import com.example.usermanager.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * ✅ 分页查询用户（支持用户名模糊搜索）
     * GET /users?page=1&size=5&username=xxx
     */
    @GetMapping
    public R<Page<User>> list(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "5") Integer size,
            @RequestParam(required = false) String username
    ) {
        Page<User> pageInfo = new Page<>(page, size);

        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        if (username != null && !username.trim().isEmpty()) {
            wrapper.like(User::getUsername, username);
        }

        userService.page(pageInfo, wrapper);
        return R.ok(pageInfo);
    }

    /**
     * 根据 ID 查询用户
     */
    @GetMapping("/{id}")
    public R<User> getById(@PathVariable Long id) {
        User user = userService.getById(id);
        return user != null ? R.ok(user) : R.fail("用户不存在");
    }

    /**
     * 添加用户
     */
    @PostMapping
    public R<Void> add(@RequestBody User user) {
        boolean save = userService.save(user);
        return save ? R.ok() : R.fail("添加失败");
    }

    /**
     * 更新用户
     */
    @PutMapping
    public R<Void> update(@RequestBody User user) {
        if (user.getId() == null) {
            return R.fail("id 不能为空");
        }
        boolean ok = userService.updateById(user);
        return ok ? R.ok() : R.fail("更新失败");
    }

    /**
     * 删除用户
     */
    @DeleteMapping("/{id}")
    public R<Void> delete(@PathVariable Long id) {
        boolean remove = userService.removeById(id);
        return remove ? R.ok() : R.fail("删除失败");
    }
}
