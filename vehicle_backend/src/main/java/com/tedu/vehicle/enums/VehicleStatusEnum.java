package com.tedu.vehicle.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum VehicleStatusEnum {

    IDLE(1,"空闲"),
    OCCUPY(2,"占用");

    private Integer code;
    private String message;

}
