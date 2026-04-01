package com.tedu.vehicle.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum DictStatusEnum {

    ACTIVE(0,"可用"),
    NOT_ACTIVE(1,"不可用");

    private Integer code;
    private String message;

}
