package com.tedu.vehicle.pojo.model;


import lombok.Data;

import java.util.Date;

@Data
public class VehicleApprovalRelaAudit {

    private Integer id;

    private Integer userId;

    private Date startTime;

    private Date endTime;

    private String imagePath;

    private String departureAddr;

    private String destinationAddr;

    private String reason;

    private String remark;

    private String rejectionReason;

    private Integer userApprovalId;

    private Integer sort;

    private Integer status;
}
