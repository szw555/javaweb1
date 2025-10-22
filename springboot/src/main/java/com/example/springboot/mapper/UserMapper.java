package com.example.springboot.mapper;

import com.example.springboot.entity.User;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserMapper
{
    @Insert("insert into `user`(username,password,name,phone,email,address,avatar) " +
            "values (#{username},#{password},#{name},#{phone},#{email},#{address},#{avatar})")
    void insert(User user);

    @Update("update `user` set username=#{username},password=#{password},name=#{name},phone=#{phone}," +
            "email=#{email},address=#{address},avatar=#{avatar} where id=#{id} ")
    void update(User user);

    @Delete("delete from `user` where id=#{id}")
    void delete(Integer id);

    @Delete("delete from `user`")
    void batchdelete(List<Integer> ids);

    @Select("select * from `user` order by id desc ")
    List<User> selectall();
    @Select("select * from `user` where id=#{id}")
    User selectid(Integer id);

    @Select("select * from `user` where name=#{name}")
    List<User> selectname(String name);

    @Select("select * from `user` where username=#{username} and name=#{name}" )
    List<User> selectmore(@Param("username") String username,@Param("name") String name);

    @Select("select * from `user`  where username=#{username} and name=#{name}")
    List<User> selectmore1(User user);

    @Select("select * from `user` where username like concat('%', #{username},'%') and name like concat('%', #{name},'%')")
    List<User> selectmo(@Param("username") String username, @Param("name") String name);

    @Select("select * from `user` where username like concat('%', #{username},'%') and name like concat('%', #{name},'%') limit #{start},#{pagesize}")
    List<User> selectpage(@Param("start") Integer start,@Param("pagesize") Integer pagesize,@Param("username") String username, @Param("name") String name);

    @Select("select * from `user` where username =#{username}")
    User selectUsername(String username);
}
