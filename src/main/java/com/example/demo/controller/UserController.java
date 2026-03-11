package com.example.demo.controller;

import com.example.demo.base.Result;
import com.example.demo.dto.LoginDTO;
import com.example.demo.pojo.User;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @Autowired
    private UserService userService;


    @GetMapping("/login")
    public Result login(@RequestBody LoginDTO loginDTO){
        return Result.success(userService.Login(loginDTO));


    }


}
