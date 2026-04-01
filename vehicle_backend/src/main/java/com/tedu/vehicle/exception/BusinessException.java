package com.tedu.vehicle.exception;

import com.tedu.vehicle.enums.ResultCodeEunm;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class BusinessException extends RuntimeException {
    private Integer code;
    private String msg;

    public BusinessException(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public BusinessException(ResultCodeEunm resultCodeEunm) {
        this.code = resultCodeEunm.getCode();
        this.msg = resultCodeEunm.getMessage();
    }

}
