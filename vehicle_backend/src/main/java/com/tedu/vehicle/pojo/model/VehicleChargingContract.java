package com.tedu.vehicle.pojo.model;

import lombok.Data;

import java.util.Date;

@Data
public class VehicleChargingContract {
    private Integer id;

    private String contractNo;

    private Integer duration;

    private Date signTime;

    private Double servicePrice;

    private String cooperativeA;

    private String cooperativeB;

    private String contactPerson;

    private String contactPhone;

    private String contractUrl;

    private Date createTime;

    private Date updateTime;

}