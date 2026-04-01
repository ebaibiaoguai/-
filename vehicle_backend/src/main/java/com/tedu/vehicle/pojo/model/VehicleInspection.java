package com.tedu.vehicle.pojo.model;

import lombok.Data;

import java.util.Date;

@Data
public class VehicleInspection {
    private Integer id;

    private String inspectionNum;

    private Date validiryDate;

    private Integer inspectionYear;

    private Date inspectionTime;

    private String inspectionItem;

    private Double inspectionFee;

    private String inspectionAddr;

    private Integer vehicleId;

    private Integer sender;

    private Integer status;

    private Date createTime;

    private Date updateTime;

}