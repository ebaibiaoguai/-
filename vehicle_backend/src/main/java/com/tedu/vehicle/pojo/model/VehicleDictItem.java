package com.tedu.vehicle.pojo.model;

import lombok.Data;

import java.util.Date;

@Data
public class VehicleDictItem {
    private Integer id;

    private Integer dictId;

    private String label;

    private String dictValue;

    private Integer sort;

    private Integer status;

    private String remark;

    private Date createTime;

    private Date updateTime;

}