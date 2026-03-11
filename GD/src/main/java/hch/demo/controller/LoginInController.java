package hch.demo.controller;

import hch.demo.base.result;
import hch.demo.pojo.Emp;
import hch.demo.pojo.UserLogin;
import hch.demo.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class LoginInController {

    @Autowired
    private LoginService loginService;

    @PostMapping ("/login")
    public result loginIn(@RequestBody UserLogin userLogin){
        Emp e = loginService.login(userLogin);
        return result.success(e);
    }
}
