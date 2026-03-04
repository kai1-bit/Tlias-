package com.kai.tlias.pojo;

import lombok.Data;

@Data
public class Result {
    // 避免自带默认值
    private Integer code;
    private String message;
    // 利用多态接受结果类
    private Object data;

    public static Result success() {
        Result result = new Result();
        result.setCode(1);
        result.setMessage("操作成功");
        return result;
    }

    public static Result success(Object object) {
        Result result = new Result();
        result.setCode(1);
        result.setMessage("操作成功");
        result.setData(object);
        return result;
    }

    public static Result error(String message) {
        Result result = new Result();
        result.setCode(0);
        result.setMessage(message);
        return result;
    }
}
