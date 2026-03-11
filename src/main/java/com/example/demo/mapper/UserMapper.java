package com.example.demo.mapper;

import com.example.demo.pojo.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface UserMapper {
    User LoginCheck(@Param("UserName") String UserName,@Param("PassWord") String PassWord);

    User checkLoginUserName(@Param("UserName") String UserName);


}
