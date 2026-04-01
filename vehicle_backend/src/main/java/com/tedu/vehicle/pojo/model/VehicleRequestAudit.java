package com.tedu.vehicle.pojo.model;

import lombok.Data;

import java.util.Date;


@Data
public class VehicleRequestAudit {
    private Integer id;

    private Integer userId;

    private Date startTime;

    private Date endTime;

    private String imagePath;

    private String departureAddr;

    private String destinationAddr;

    private String reason;

    private String remark;

    private Integer auditStatus;

    private Integer vehicleId;

    private String rejectionReason;

}