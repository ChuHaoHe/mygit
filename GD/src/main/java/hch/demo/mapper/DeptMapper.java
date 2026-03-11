package hch.demo.mapper;

import hch.demo.pojo.Dept;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Component;


import java.util.List;

@Mapper
public interface DeptMapper {

    List<Dept> checklist();

    void deleteById(int id);

    void add(Dept dept);
}
