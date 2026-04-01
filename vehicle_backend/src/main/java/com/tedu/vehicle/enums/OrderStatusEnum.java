package com.tedu.vehicle.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum OrderStatusEnum {

    SETTLED(0, "已结算"),
    UN_SETTLED(1, "未结算");

    private Integer code;
    private String message;

}
