package com.kai.tlias.Controller;

import org.springframework.web.bind.annotation.RestController;

import com.kai.tlias.Service.DeptService;
import com.kai.tlias.pojo.Result;

import lombok.extern.slf4j.Slf4j;

import com.kai.tlias.pojo.Dept;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@Slf4j
@RestController
public class DeptController {
    // 面向接口编程
    @Autowired
    private DeptService deptService;
    
    @RequestMapping(value = "/depts",method = RequestMethod.GET)
    public Result list() {
        // 日志输出信息
        log.info("查询所有部门信息，初始化网页");
        
        List<Dept> list = deptService.findall();
        return Result.success(list);
    }

    @RequestMapping(value="/depts",method = RequestMethod.DELETE)
    public Result del(@RequestParam("id") Integer deptid) {
        log.info("删除部门信息");
        deptService.del(deptid);
        return Result.success();
    }

    @RequestMapping(value="/depts",method = RequestMethod.POST)
    // @RequestBody 获取请求体中的数据(而不是参数) 封装再dept对象中相应的字段中
    public Result add(@RequestBody Dept dept) {
        log.info("添加部门信息");
        deptService.add(dept.getName());
        return Result.success();
    }

    @RequestMapping(value="/depts/{id}",method = RequestMethod.GET)
    public Result show(@PathVariable("id") Integer deptId){
        log.info("回显部门信息");
        Dept dept = deptService.show(deptId);
        return Result.success(dept);
    }

    @RequestMapping(value="/depts",method = RequestMethod.PUT)
    public Result update(@RequestBody Dept dept) {
        log.info("修改部门信息");
        deptService.update(dept.getId(),dept.getName());
        return Result.success();
    }
    
}
