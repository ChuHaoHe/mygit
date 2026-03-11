package hch.demo.service.impl;


import hch.demo.mapper.DeptMapper;
import hch.demo.pojo.Common;
import hch.demo.pojo.Dept;
import hch.demo.service.DeptService;
import hch.demo.utils.WebSocketUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DeptServiceImp implements DeptService {

    @Autowired
    private DeptMapper deptMapper;

    @Autowired
    private WebSocketUtils webSocketUtils;

    @Autowired
    private Common common;

    @Override
    public List<Dept> checklist() {
        List<Dept> checklist = deptMapper.checklist();
        return checklist;
    }

    @Override
    @Transactional
    public void deleteById(int id) {
        deptMapper.deleteById(id);
    }

    @Override
    public void add(Dept dept) {
        deptMapper.add(dept);
    }
}

