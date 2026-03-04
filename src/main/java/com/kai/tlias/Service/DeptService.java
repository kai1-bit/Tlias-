package com.kai.tlias.Service;

import com.kai.tlias.pojo.Dept;

import java.util.List;

// 该接口用于实现所有关于不萌的业务逻辑
public interface DeptService {
    public abstract List<Dept> findall();

    public abstract void del(Integer deptid);

    public abstract void add(String name);

    public abstract Dept show(Integer deptId);

    public abstract void update(Integer id, String name);
}
