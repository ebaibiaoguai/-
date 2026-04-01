package com.tedu.vehicle.pojo.model;

import lombok.Data;

import java.util.Date;

@Data
public class VehicleRegistration {
    private Integer id;

    private String license;

    private Integer userId;

    private Date exitTime;

    private String address;

    private String inOutType;

    private String remark;

}