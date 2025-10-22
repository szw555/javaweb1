package com.example.springboot.entity;

import lombok.Data;


@Data
public class User
{
    private Integer id;
    private String username;
    private String password;
    private String email;
    private String phone;
    private String address;
    private String name;
    private String avatar;
    private String token;
}
