package hch.demo.mapper;

import hch.demo.pojo.Emp;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface EmpMapper2 {
    List<Emp> pageQuery(int begin, int size);

    List<Emp> list ();

    int total();
}
