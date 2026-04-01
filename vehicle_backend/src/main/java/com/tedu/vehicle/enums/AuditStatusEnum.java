package com.tedu.vehicle.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum AuditStatusEnum {


    CANCELED(0, "撤销"),
    PENDING(1, "审核中"),
    APPROVED(2, "已审核"),
    REJECTED(3, "驳回"),
    ASSIGNED(4, "已分配用车"),
    USERPENDING(5, "待我审核中"),
    END(6, "工单已结束");


    private Integer code;
    private String message;
}
