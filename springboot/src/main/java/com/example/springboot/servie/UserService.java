package com.example.springboot.servie;

import cn.hutool.core.util.RandomUtil;
import com.example.springboot.entity.User;
import com.example.springboot.exception.ServiceException;
import com.example.springboot.mapper.UserMapper;
import com.example.springboot.utils.TokenUtils;
import com.sun.xml.internal.messaging.saaj.packaging.mime.internet.HeaderTokenizer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService
{
    @Autowired
    UserMapper userMapper;
    public void insertuser(User user)
    {
        userMapper.insert(user);

    }

    public void updateuser(User user)
    {
        userMapper.update(user);
    }

    public void deleteuser(Integer id) {
    userMapper.delete(id);
    }

    public void batchdeleteuser(List<Integer> ids) {
        userMapper.batchdelete(ids);
    }

    public List<User> selectall()
    {
        return userMapper.selectall();
    }

    public User selectid(Integer id)

    {
        return userMapper.selectid(id);
    }

    public List<User> selectname(String name)
    {
        return userMapper.selectname(name);
    }

    public List<User> selectmore(String username,String name) {
        return  userMapper.selectmore(username,name);
    }

    public List<User> selectmore1(User user) {
        return userMapper.selectmore1(user);
    }

    public List<User> selectmo(String username, String name) {
        return userMapper.selectmo(username,name);
    }

    public List<User> selectpage(Integer pagenum,Integer pagesize,String username, String name)
    {
        Integer start = (pagenum-1)*pagesize;
        return userMapper.selectpage(start,pagesize,username,name);
    }

    public User login(User user)
    {

        User userdb=userMapper.selectUsername(user.getUsername());
        if(userdb==null)
        {
            throw new ServiceException("账号不存在");
        }
        String token = TokenUtils.createToken(userdb.getId().toString(), userdb.getPassword());
        userdb.setToken(token);
        return userdb;
    }

    public User Register(User user) {
        User userdb=userMapper.selectUsername(user.getUsername());
        if(userdb!=null)
        {
            throw new ServiceException("账号已存在");
        }
        user.setName(user.getUsername());
        userMapper.insert(user);
        return user;
    }
}
