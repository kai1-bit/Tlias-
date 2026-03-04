package com.kai.tlias.Mapper;

import java.time.LocalDateTime;
import java.util.List;

import com.kai.tlias.pojo.Dept;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper // 自动添加到容器中
public interface DeptMapper {

    
    @Select("select * from dept order by update_time desc")
    public List<Dept> findall();

    @Delete("delete from dept where id=#{id}")
    public void del(Integer id);

    @Insert("insert into dept(name,create_time,update_time) values(#{name},#{createTime},#{updateTime})")
    public void add(String name, LocalDateTime createTime,LocalDateTime updateTime);

    @Select("select * from dept where id=#{id}")
    public Dept show(Integer id);

    @Update("update dept set name = #{name} , update_time = #{updateTime} where id = #{id}")
    public void update(Integer id,String name,LocalDateTime updateTime);
}
