package com.tedu.vehicle.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum GeoFenceStatusEnum {

    RECTANGLE("1"),
    OPEEN("1"),
    BOUND("1"),
    UNBOUND("1"),
    ROUND("1");



    private String code;

}
