package com.kai.tlias.Service.Serviceimpl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.kai.tlias.Mapper.EmpExprMapper;
import com.kai.tlias.Mapper.EmpMapper;
import com.kai.tlias.Service.EmpService;
import com.kai.tlias.pojo.EmpQuireParam;
import com.kai.tlias.pojo.emp;
import com.kai.tlias.pojo.emp_expr;
import com.kai.tlias.pojo.pageResult;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class EmpServiceimp implements EmpService {
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private EmpExprMapper empExprMapper;

    @Override
    public pageResult<emp> list(EmpQuireParam empQuireParam) {
        log.info("服务层启动");
        // 计算初始索引 原始方法
        // int index = (pageNum-1)*pageSize;
        // return empMapper.list(index,pageSize);

        //仅仅作分页配置操作 
        PageHelper.startPage(empQuireParam.getPageNum(),empQuireParam.getPageSize());
        Page<emp> p = empMapper.list(empQuireParam);
        // List<emp> emplist = empMapper.list(); page继承自arraylist 用list接受发生了隐式转换 运用多态转换
        // Page<emp> p = (Page<emp>) emplist;
        return new pageResult<emp>(p.getTotal(),p.getResult());
    }

    // @Override
    // public long sum() {
    //     return empMapper.sum();
    // }

    @Override
    public void add(emp emp) {
        emp.setCreateTime(LocalDateTime.now());
        emp.setUpdateTime(LocalDateTime.now());
        // 执行完该方法后 会返回一个员工id 主键返回 为emp中属性自动赋值
        empMapper.addemp(emp);
        log.info("主键返回{}",emp.getId());
        // 批量插入员工详细信息
        List<emp_expr> elist =  emp.getExprList();
        if(!org.springframework.util.CollectionUtils.isEmpty(elist)){
            elist.forEach(emp_expr -> emp_expr.setEmpId(emp.getId()));
            empExprMapper.addempExpr(elist);
        }
    }

    @Override
    public void delete(List<Integer> ids) {
        empMapper.delete(ids);
    }
}
