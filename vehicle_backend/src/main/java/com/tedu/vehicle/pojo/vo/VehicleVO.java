package com.tedu.vehicle.pojo.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;


@ApiModel("车辆基本信息响应结果")
@Data
public class VehicleVO {

    @ApiModelProperty("id")
    private Integer id;

    @ApiModelProperty("品牌")
    private String brand;

    @ApiModelProperty("车辆牌号")
    private String license;

    @ApiModelProperty("车辆型号")
    private String model;

    @ApiModelProperty("车辆识别码")
    private String identificationCode;

    @ApiModelProperty("车辆排量")
    private String vehicleDisplacement;

    @ApiModelProperty("车辆状态：1=空闲 2=占用")
    private Integer vehicleStatus;

    @ApiModelProperty("车辆类型")
    private String vehicleType;

    @ApiModelProperty("车辆颜色")
    private String color;

    @ApiModelProperty("里程数")
    private Double kilometres;

    @ApiModelProperty("上牌时间")
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date registrationTime;

    @ApiModelProperty("购买时间")
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date buyTime;

    @ApiModelProperty("购买价格")
    private Double buyMoney;

    @ApiModelProperty("电池类型")
    private String batteryType;

    @ApiModelProperty("创建时间")
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date createTime;

    @ApiModelProperty("更新时间")
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date updateTime;

}
