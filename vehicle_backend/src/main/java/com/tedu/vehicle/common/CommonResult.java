package com.tedu.vehicle.common;

import com.tedu.vehicle.enums.ResultCodeEunm;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.io.Serializable;

@ApiModel("响应结果")
@Data
@AllArgsConstructor
public class CommonResult<T> implements Serializable {

    private static final long serialVersionUID = -1L;

    @ApiModelProperty("响应码")
    private Integer code;

    @ApiModelProperty("响应信息")
    private String message;

    @ApiModelProperty("响应数据")
    private T data;

    private CommonResult() {
    }

    /**
     * 成功返回结果
     */

    public static <T> CommonResult<T> success() {
        return new CommonResult<T>(ResultCodeEunm.SUCCESS.getCode(), ResultCodeEunm.SUCCESS.getMessage(), null);
    }


    public static <T> CommonResult<T> success(T data) {
        return new CommonResult<T>(ResultCodeEunm.SUCCESS.getCode(), ResultCodeEunm.SUCCESS.getMessage(), data);
    }

    public static <T> CommonResult<T> success(T data, String message) {
        return new CommonResult<T>(ResultCodeEunm.SUCCESS.getCode(), message, data);
    }


    /**
     * 失败返回结果
     */
    public static <T> CommonResult<T> failed() {
        return new CommonResult<T>(ResultCodeEunm.FAILED.getCode(), ResultCodeEunm.FAILED.getMessage(), null);
    }

    public static <T> CommonResult<T> failed(Integer code, String message) {
        return new CommonResult<T>(code, message, null);
    }

    public static <T> CommonResult<T> failed(ResultCodeEunm resultCodeEunm) {
        return new CommonResult<T>(resultCodeEunm.getCode(), resultCodeEunm.getMessage(), null);
    }

}

