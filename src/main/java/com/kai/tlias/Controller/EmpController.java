package com.kai.tlias.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.kai.tlias.Service.EmpService;
import com.kai.tlias.pojo.EmpQuireParam;
import com.kai.tlias.pojo.Result;
import com.kai.tlias.pojo.emp;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
public class EmpController {

    @Autowired
    private EmpService empService;
    //  分页查询 and 条件查询（匹配到参数就接受 剩下的条件查询参数是打包传递的）
//     @RequestMapping(value = "/emps",method = RequestMethod.GET)
//     public Result list(@RequestParam(defaultValue = "1") Integer pageNum,@RequestParam(defaultValue = "10") Integer pageSize,
//     String name,Integer gender,@DateTimeFormat(pattern = "yyyy-hh-dd")LocalDate begin,@DateTimeFormat(pattern = "yyyy-hh-dd")LocalDate end
// ){
//         log.info("查询所有员工信息，初始化网页");
//         log.info("当前页码：{}",pageNum);
//         log.info("当前页大小：{}",pageSize);
//         return Result.success(empService.list(pageNum,pageSize,name,gender,begin,end));
        
//     }
// }
@RequestMapping(value = "/emps",method = RequestMethod.GET)
    public Result list(EmpQuireParam empQuireParam){
        log.info("查询所有员工信息，初始化网页");
        log.info(empQuireParam.toString());
        return Result.success(empService.list(empQuireParam));
        
    }


@RequestMapping(value = "/emps",method = RequestMethod.POST)
    public Result add(@RequestBody emp emp){
        empService.add(emp);
        return Result.success();
    }

@RequestMapping(value = "/emps",method = RequestMethod.DELETE)
    public Result delete(@RequestParam("ids") List<Integer> ids){
        log.info("删除员工信息的主键列表：{}",ids.toString());
        empService.delete(ids);
        return Result.success();
    }
}    