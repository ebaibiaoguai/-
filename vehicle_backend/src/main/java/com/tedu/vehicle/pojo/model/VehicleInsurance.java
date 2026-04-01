package com.tedu.vehicle.pojo.model;

import lombok.Data;

import java.util.Date;

@Data
public class VehicleInsurance {
    private Integer id;

    private String policyNum;

    private String insuranceCompany;

    private Double insuranceFee;

    private Date startTime;

    private Integer insurancePeriod;

    private Integer applicantId;

    private Integer insuredId;

    private String contactPerson;

    private String contactPhone;

    private Integer vehicleId;

    private Integer insuranceType;

    private Integer status;

    private Date createTime;

    private Date updateTime;


}