package com.tedu.vehicle.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum InspectionStatusEnum {

    PASS(1,"通过"),
    FAILED(2,"未通过");

    private Integer code;
    private String message;

}
