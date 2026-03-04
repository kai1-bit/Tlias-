package com.kai.tlias.Service.Serviceimpl;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kai.tlias.Mapper.DeptMapper;
import com.kai.tlias.Service.DeptService;
import com.kai.tlias.pojo.Dept;

@Service
public class DeptServiceImpl implements DeptService {
    @Autowired
    DeptMapper deptMapper;
    @Override
    public List<Dept> findall() {
        return deptMapper.findall();
    }

    @Override
    public void del(Integer deptid) {
        deptMapper.del(deptid);
    }

    @Override
    public void add(String name) {
        LocalDateTime creattime = LocalDateTime.now();
        LocalDateTime updateTime = LocalDateTime.now();
        deptMapper.add(name , creattime , updateTime);
    }

    @Override
    public Dept show(Integer deptId) {
        return deptMapper.show(deptId);
    }

    @Override
    public void update(Integer deptId, String name) {
        LocalDateTime updateTime = LocalDateTime.now();
        deptMapper.update(deptId, name, updateTime);
    }
}
