package com.example.demo.service;


import com.example.demo.controller.CodeController;
import com.example.demo.dto.LoginDTO;
import com.example.demo.mapper.UserMapper;
import com.example.demo.pojo.User;
import com.example.demo.utils.ThreadLocalCache;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public User Login(LoginDTO loginDTO) {
        String username = loginDTO.getUsername();

        User user = userMapper.checkLoginUserName(username);
        if(user == null){

        }
        String password = loginDTO.getPassword();
        return userMapper.LoginCheck(username, password);
    }
}
