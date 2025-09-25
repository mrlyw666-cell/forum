package com.lyw.forum.common.enums;


public enum ResultCode {
    SUCCESS(0, "操作成功"),
    FAILED(1000, "操作失败"),
    FAILED_UNAUTHORIZED(1001, "用户未授权"),
    FAILED_PARAMS_VALIDATE(1002, "参数验证失败"),
    FAILED_FORBIDDEN(1003, "禁止访问"),
    FAILED_CREATE(1004, "创建失败"),
    FAILED_NOT_EXISTS(1005, "数据不存在"),

    //用户相关
    FAILED_USER_EXISTS(1101, "用户已存在"),
    FAILED_USER_NOT_EXISTS(1102, "用户不存在"),
    FAILED_LOGIN(1103, "用户名或密码错误"),
    FAILED_USER_BANNED(1104, "用户被禁言, 请联系管理员, 并且重新登录"),
    FAILED_TWO_PWD_NOT_SAME(1105, "两次密码不一致"),
    FAILED_USER_ARTICLE_COUNT(1106, "更新用户帖子数量失败"),
    FAILED_USER_NOT_MODIFY(1107, "用户信息未修改"),

    //版块相关
    FAILED_BOARD_ARTICLE_COUNT(1201, "更新板块帖子数量失败"),
    FAILED_BOARD_BANNED(1202, "版块状况异常"),
    FAILED_BOARD_NOT_EXISTS(1203, "版块不存在"),

    //帖子相关
    FAILED_ARTICLE_NOT_EXISTS(1301, "帖子不存在"),
    FAILED_ARTICLE_BANNED(1302, "帖子状况异常"),

    //服务相关
    ERROR_SERVICES(2000, "服务异常"),
    ERROR_IS_NULL(2001, "数据为空"),
    FAILED_UPDATE(2002, "更新失败");

    //状态码
    int code;
    //描述信息
    String message;

    ResultCode(int code, String message) {
        this.code = code;
        this.message = message;
    }
    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public String toString() {
        return "code: " + code + ", " + "message: " + message;
    }

}
