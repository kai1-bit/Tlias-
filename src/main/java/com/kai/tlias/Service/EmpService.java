package com.kai.tlias.Service;


import java.util.List;

import com.kai.tlias.pojo.EmpQuireParam;
import com.kai.tlias.pojo.emp;
import com.kai.tlias.pojo.pageResult;

public interface EmpService {
    // public abstract pageResult<emp> list(Integer pageNum,Integer pageSize,String name,Integer gender,LocalDate begin,LocalDate end);
    public abstract pageResult<emp> list(EmpQuireParam empQuireParam);

    // public abstract long sum();
    public abstract void add(emp emp);

    public abstract void delete(List<Integer> ids);
}
