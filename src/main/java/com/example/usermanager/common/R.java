package com.example.usermanager.common;

import lombok.Data;

@Data
public class R<T> {
    private int code;       // 状态码
    private String message; // 提示信息
    private T data;         // 数据内容

    // 成功
    public static <T> R<T> ok(T data) {
        R<T> r = new R<>();
        r.setCode(200);
        r.setMessage("操作成功");
        r.setData(data);
        return r;
    }

    // 成功无数据
    public static <T> R<T> ok() {
        return ok(null);
    }

    // 失败
    public static <T> R<T> fail(String message) {
        R<T> r = new R<>();
        r.setCode(400);
        r.setMessage(message);
        r.setData(null);
        return r;
    }
}
