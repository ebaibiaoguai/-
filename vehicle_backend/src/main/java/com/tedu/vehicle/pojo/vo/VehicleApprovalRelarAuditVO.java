package com.tedu.vehicle.pojo.vo;


import lombok.Data;

import java.util.Date;

@Data
public class VehicleApprovalRelarAuditVO {

    private Integer id;

    private Integer username;

    private Date startTime;

    private Date endTime;

    private String departureAddr;

    private String destinationAddr;

    private String reason;

    private String remark;

    private String rejectionReason;

    private Integer sort;

    private Integer status;
}
