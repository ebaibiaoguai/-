package com.tedu.vehicle.enums;

import lombok.Getter;

@Getter
public enum VehicleUserStatusEnum {
    ACTIVE(0),
    INACTIVE(1);
    private int value; // 对应的 tinyint 值

    VehicleUserStatusEnum(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
