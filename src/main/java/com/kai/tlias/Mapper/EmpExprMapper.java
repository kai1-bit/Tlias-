package com.kai.tlias.Mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.kai.tlias.pojo.emp_expr;

@Mapper
public interface EmpExprMapper {

    
    public void addempExpr(@Param("empExpr")List<emp_expr> empExpr);
}
