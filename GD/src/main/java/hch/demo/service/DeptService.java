package hch.demo.service;

import hch.demo.pojo.Dept;

import java.util.List;

public interface DeptService {

    List<Dept> checklist();

    void deleteById(int id);

    void add(Dept dept);
}
