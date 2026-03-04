package com.kai.tlias.Mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.github.pagehelper.Page;
import com.kai.tlias.pojo.EmpQuireParam;
import com.kai.tlias.pojo.emp;

@Mapper
public interface EmpMapper {

    // pagehelper 分页插件自动补全了分页条件 并完成了总数居的统计 还封装了其他信息 可以查看源码
    // @Select("select e.*,d.name dept from emp e left join dept d on e.dept_id = d.id")
    // public Page<emp> list(String name,Integer gender,LocalDate begin,LocalDate end);

    // 在sql中书写的占位符会自动将对象中的属性拿出赋值
    public Page<emp> list(EmpQuireParam empQuireParam);
    // @Select("select count(*) from emp")
    // public long sum();

    // 可能要用到动态sql 所以使用xml映射sql
    // 主键返回
    // @Options(useGeneratedKeys = true,keyProperty = "id")
    public void addemp(emp emp);

    public void delete(@Param("ids") List<Integer> ids);
}
