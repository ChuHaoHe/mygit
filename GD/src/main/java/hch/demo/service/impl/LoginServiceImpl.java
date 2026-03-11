package hch.demo.service.impl;

import hch.demo.mapper.LoginMapper;
import hch.demo.pojo.Emp;
import hch.demo.pojo.UserLogin;
import hch.demo.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import javax.rmi.CORBA.Util;

@Service
public class LoginServiceImpl implements LoginService {

    @Autowired
    private LoginMapper loginMapper;

    @Override
    public Emp login(UserLogin userLogin) {
        Emp login = loginMapper.login(userLogin);
        return login;
    }
}
