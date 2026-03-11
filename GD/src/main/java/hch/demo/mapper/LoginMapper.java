package hch.demo.mapper;

import hch.demo.pojo.Emp;
import hch.demo.pojo.UserLogin;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface LoginMapper {
    Emp login(UserLogin userLogin);
}
