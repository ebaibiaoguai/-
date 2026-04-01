package com.tedu.vehicle.pojo.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

@Data
public class VehicleMaintenanceVO {

    private Integer id;

    private String maintenanceItem;

    private Integer vehicleId;

    private String brand;

    private String maintenancePerson;

    private String maintenanceAddr;

    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date maintenanceTime;

    private Double maintenanceFee;

    private String maintenanceStatus;

    private String maintenanceMaterial;

    private Integer sender;

    private String senderName;

    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date createTime;

    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date updateTime;
}
