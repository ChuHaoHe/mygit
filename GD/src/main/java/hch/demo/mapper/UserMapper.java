package hch.demo.mapper;

import hch.demo.pojo.Emp;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface UserMapper {

    List<Emp> selectall();
     Emp SelectById(int id);
     List<Emp> selectByCondition(@Param("email")String email, @Param("emp_name")String name);
     List<Emp> selectPage(@Param("offset") int offset, @Param("size") int size);

     void insert(Emp user);
     void deleteById(int id );
     @Select("")
     List<Object> getUser(Long userId);

}
