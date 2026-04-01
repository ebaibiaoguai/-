package com.tedu.vehicle.pojo.model;

import lombok.Data;

import java.util.Date;

@Data
public class VehicleMaintenance {
    private Integer id;

    private String maintenanceItem;

    private Integer vehicleId;

    private String maintenancePerson;

    private String maintenanceAddr;

    private Date maintenanceTime;

    private Double maintenanceFee;

    private String maintenanceStatus;

    private String maintenanceMaterial;

    private Integer sender;

    private Date createTime;

    private Date updateTime;

}