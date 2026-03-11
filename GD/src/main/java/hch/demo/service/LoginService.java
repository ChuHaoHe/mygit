package hch.demo.service;

import hch.demo.pojo.Emp;
import hch.demo.pojo.UserLogin;


public interface LoginService {

    Emp login(UserLogin userLogin);

}
