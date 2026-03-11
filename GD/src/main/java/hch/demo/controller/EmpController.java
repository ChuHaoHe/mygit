package hch.demo.controller;

import hch.demo.base.result;
import hch.demo.pojo.Emp;
import hch.demo.pojo.PageBean;
import hch.demo.service.EmpService;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class EmpController {
    @Autowired
    private EmpService empService;

    @GetMapping("/pageQuery/{page}/{size}")
    public result pageQuery(@PathVariable int page ,@PathVariable int size) {
       List<Emp> emps = empService.pageQuery(page, size);
       int total = empService.total();
       PageBean pageBean = new PageBean(total, emps);
        return result.success(pageBean);
    }

    @GetMapping("/emplist")
    public result listEmp(
            @RequestParam(value = "page", defaultValue = "1") int pageNum,
            @RequestParam(value = "size", defaultValue = "10") int pageSize) {
        PageBean pageBean = empService.list(pageNum, pageSize);
        return result.success(pageBean);
    }
}
