package com.lyw.forum.pojo.response;

import com.lyw.forum.common.enums.ResultCode;
import lombok.Data;

@Data
public class AppResult<T> {

    //状态码
    private int code;
    //描述信息
    private String message;
    private T data;

    public AppResult(int code, String message) {
        this(code, message, null);
    }

    public AppResult(int code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    //成功
    public static AppResult success() {
        return new AppResult(ResultCode.SUCCESS.getCode(), ResultCode.SUCCESS.getMessage());
    }

    public static AppResult success(String message) {
        return new AppResult(ResultCode.SUCCESS.getCode(), message);
    }

    public static <T> AppResult<T>  success(T data) {
        return new AppResult(ResultCode.SUCCESS.getCode(), ResultCode.SUCCESS.getMessage(), data);
    }

    public static <T> AppResult<T>  success(String message, T data) {
        return new AppResult(ResultCode.SUCCESS.getCode(), message, data);
    }

    //失败
    public static AppResult fail() {
        return new AppResult(ResultCode.FAILED.getCode(), ResultCode.FAILED.getMessage());
    }

    public static AppResult fail(String message) {
        return new AppResult(ResultCode.FAILED.getCode(), message);
    }

    public static AppResult fail(ResultCode resultCode) {
        return new AppResult(resultCode.getCode(), resultCode.getMessage());
    }

}
