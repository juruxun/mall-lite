package com.blake.malllite.common;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ResultCode {
    //成功
    SUCCESS(200, "success"),
    //客户端错误
    PARAM_ERROR(400,"参数错误"),

    UNAUTHORIZED(401,"未登录"),

    FORBIDDEN(403,"没有权限"),

    NOT_FOUND(404,"资源不存在"),
    //服务器错误
    SERVER_ERROR(500,"服务器异常"),
    @Deprecated
    FAILED(500, "系统异常");

    private final Integer code;
    private final String message;



}
