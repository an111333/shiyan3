package stu.helloserver.controller;

import org.springframework.web.bind.annotation.*;
import stu.helloserver.common.Result;

/**
 * 核心测试接口（附加题之前版本）
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

    // 1. 删除接口（核心测试用例：需Token）
    @DeleteMapping("/{id}")
    public Result<String> deleteUser(@PathVariable("id") Long id) {
        String data = "删除成功，ID为" + id + "的用户已被删除";
        return Result.success(data);
    }

    // 2. 登录接口（唯一放行接口）
    @PostMapping("/login")
    public Result<String> login() {
        String data = "登录成功，已生成Token";
        return Result.success(data);
    }
}