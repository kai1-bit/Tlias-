package com.kai.tlias.pojo;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class emp {
    private Integer id;
    private String username;
    private String password;
    private String name;
    private Integer gender;
    private String phone;
    private Integer salary;
    private String image;
    private LocalDate entryDate;
    private Integer deptId;
    private String job;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

    // 接受部门名称
    private String dept;
    // 接受员工详细信息列表 想要接受 必须与请求参数名一致
    private List<emp_expr> exprList;
}
