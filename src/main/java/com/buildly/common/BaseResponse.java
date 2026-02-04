package com.buildly.common;

import com.buildly.exception.ErrorCode;
import lombok.Data;

import java.io.Serializable;

/**
 * @author Tavis
 * @date 2026-02-04
 * @desc 统一响应结果封装
 */
@Data
public class BaseResponse<T> implements Serializable {

    private int code;

    private T data;

    private String message;

    public BaseResponse(int code, T data, String message) {
        this.code = code;
        this.data = data;
        this.message = message;
    }

    public BaseResponse(int code, T data) {
        this(code, data, "");
    }

    public BaseResponse(ErrorCode errorCode) {
        this(errorCode.getCode(), null, errorCode.getMessage());
    }
}
