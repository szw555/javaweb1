package com.example.springboot.Controller;

import cn.hutool.core.util.StrUtil;
import com.example.springboot.Common.Result;
import com.example.springboot.entity.User;
import com.example.springboot.servie.UserService;
import org.apache.tomcat.util.codec.binary.StringUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
public class WebController
{
    @Resource
    UserService userService;
    @GetMapping("/")
    public Result Hello()
    {
        return Result.success("success");
    }

    @PostMapping("/login")
    public Result Login(@RequestBody User user)
    {
        if(StrUtil.isBlank(user.getUsername()) || StrUtil.isBlank(user.getPassword()))
        {
            return Result.error("输入错误");
        }
        user = userService.login(user);
        return Result.success(user);
    }
    @PostMapping("/Register")
    public Result register(@RequestBody User user)
    {
        if(StrUtil.isBlank(user.getUsername()) || StrUtil.isBlank(user.getPassword()))
        {
            return Result.error("数据输入不合法");
        }
        if(user.getUsername().length()>10 || user.getPassword().length()>20)
        {
            return Result.error("数据输入不合法");
        }
        user = userService.Register(user);
        return Result.success(user);
    }
}
