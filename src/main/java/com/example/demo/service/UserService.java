package com.example.demo.service;

import com.example.demo.dto.LoginDTO;
import com.example.demo.pojo.User;

public interface UserService {

    User Login(LoginDTO loginDTO);
}
