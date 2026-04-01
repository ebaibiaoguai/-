package com.tedu.vehicle.pojo.model;

import lombok.Data;

import java.util.Date;

@Data
public class VehicleDict {
    private Integer id;

    private String dictName;

    private String dictType;

    private Integer status;

    private String remark;

    private Date createTime;

    private Date updateTime;

}