package com.tedu.vehicle.pojo.model;

import lombok.Data;

import java.util.Date;

@Data
public class VehicleBaseInfo {

    private Integer id;

    private String brand;

    private String license;

    private String model;

    private String identificationCode;

    private String vehicleDisplacement;

    private Integer vehicleStatus;

    private String vehicleType;

    private String color;

    private Double kilometres;

    private Date registrationTime;

    private Date buyTime;

    private Double buyMoney;

    private String batteryType;

    private Date createTime;

    private Date updateTime;

    private String geocarStatus;

}