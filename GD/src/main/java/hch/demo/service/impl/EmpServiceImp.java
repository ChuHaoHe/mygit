package hch.demo.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import hch.demo.mapper.EmpMapper2;
import hch.demo.pojo.Emp;
import hch.demo.pojo.PageBean;
import hch.demo.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpServiceImp implements EmpService {

    @Autowired
    private EmpMapper2 empMapper2;

    @Override
    public int total() {
        return empMapper2.total();
    }


    public List<Emp> pageQuery(int page, int size) {
      int begin = (page-1)*size;
        return  empMapper2.pageQuery(begin, size);
    }

    @Override
    public PageBean list(int start, int pageSize) {
        PageHelper.startPage(start,pageSize);
        List<Emp> empList = empMapper2.list();
        Page<Emp> p = (Page<Emp>) empList;
        PageBean pageBean = new PageBean(p.getTotal(),p.getResult());
        return pageBean;
    }

}
