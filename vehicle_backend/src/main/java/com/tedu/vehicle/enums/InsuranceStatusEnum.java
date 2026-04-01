package com.tedu.vehicle.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum InsuranceStatusEnum {

    EXPIRED(1, "已过期"),
    VALID(2, "未过期");

    private Integer code;
    private String message;

}
