package hch.demo.service;

import hch.demo.pojo.Emp;
import hch.demo.pojo.PageBean;

import java.util.List;
public interface EmpService {

    List<Emp> pageQuery(int page, int size);

    PageBean list(int start , int pageSize);

    int total();
}
