package com.example.springboot.Controller;

import com.example.springboot.Common.AuthAccess;
import com.example.springboot.Common.Result;
import com.example.springboot.entity.User;
import com.example.springboot.servie.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


@CrossOrigin
@RestController
@RequestMapping("/user")
public class UserController
{

    @Autowired
    UserService userService;
    @PostMapping("/add")
    public Result add(@RequestBody User user)
    {
        try{
            userService.insertuser(user);
        }
        catch(Exception e)
        {
            if(e instanceof DuplicateKeyException)
            {
                return Result.error("插入数据库错误");
            }
            else {
                return Result.error("系统错误");
            }
        }

        return Result.success();
    }
    @PutMapping("/update")
    public Result update(@RequestBody User user)
    {

        userService.updateuser(user);
        return Result.success();
    }
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id)
    {
        userService.deleteuser(id);
        return Result.success();
    }
    @GetMapping("/selectall")
    public Result select()
    {
        List<User> userList = userService.selectall();
        return Result.success(userList);
    }

    @GetMapping("/selectid/{id}")
    public Result selectid(@PathVariable Integer id)
    {
        User user = userService.selectid(id);
        return Result.success(user);
    }
    @GetMapping("/selectname/{name}")
    public Result selectname(@PathVariable String name)
    {
        List<User>userList = userService.selectname(name);
        return Result.success(userList);
    }
    @GetMapping("/selectmore")
    public Result selectmore(@RequestParam String username,@RequestParam String name)
    {
        List<User>userList = userService.selectmore(username,name);
        return Result.success(userList);
    }
    @GetMapping("/selectmore1")
    public Result selectmore(@RequestBody User user)
    {
        List<User>userList = userService.selectmore1(user);
        return Result.success(userList);
    }
    @GetMapping("/selectmo")
    public Result selectmo(@RequestParam String username,@RequestParam String name)
    {
        List<User>userList = userService.selectmo(username,name);
        return Result.success(userList);
    }
    @GetMapping("/selectpage")
    public Result selectpage(@RequestParam  Integer pagenum,
                             @RequestParam Integer pagesize,
                             @RequestParam String username,
                             @RequestParam String name)
    {
        List<User>userList = userService.selectpage(pagenum,pagesize,username,name);
        Map<String,Object> result=new HashMap<>();
        result.put("userList",userList);
        result.put("total",0);
        return Result.success(result);
    }
}
