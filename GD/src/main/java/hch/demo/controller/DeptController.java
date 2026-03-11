package hch.demo.controller;

import hch.demo.base.result;
import hch.demo.mapper.DeptMapper;
import hch.demo.pojo.Dept;
//import hch.demo.service.DeptService;
import hch.demo.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
public class DeptController {
    @Autowired
    private DeptService deptService;

    @GetMapping ("/depts")
    public result list(){
        log.info("查询全部部门数据");
        List<Dept> deptlist = deptService.checklist();
        return result.success(deptlist);
    }

    @DeleteMapping("/dept/{id}")
    public result deleteById(@PathVariable int id){
        deptService.deleteById(id);
        return result.success();
    }
    @PostMapping("/depts")
    public result add(@RequestBody Dept dept){
        deptService.add(dept);
        return result.success();
    }

}
