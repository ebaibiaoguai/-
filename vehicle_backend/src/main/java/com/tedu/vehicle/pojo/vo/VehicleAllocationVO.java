package com.tedu.vehicle.pojo.vo;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel("分配用车响应结果")
public class VehicleAllocationVO {

    @ApiModelProperty("申请单id")
    private Integer id;

    @ApiModelProperty("申请人ID")
    private Integer userId;

    @ApiModelProperty("申请人昵称")
    private String username;

    @ApiModelProperty("开始时间")
    private Date startTime;

    @ApiModelProperty("结束时间")
    private Date endTime;

    @ApiModelProperty("出发地点")
    private String departureAddr;

    @ApiModelProperty("目的地点")
    private String destinationAddr;

    @ApiModelProperty("出车原因")
    private String reason;

    @ApiModelProperty("备注")
    private String remark;

    @ApiModelProperty("分配车辆id")
    private Integer vehicleId;

    @ApiModelProperty("车辆牌号")
    private String license;

    @ApiModelProperty("车辆型号")
    private String model;

    @ApiModelProperty("围栏名称")
    private String geoFenceName;
}
