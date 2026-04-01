package com.tedu.vehicle.pojo.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;


@ApiModel("订单基本信息响应结果")
@Data
public class VehicleOrderVO {

    @ApiModelProperty("id")
    private Integer id;

    @ApiModelProperty("订单号")
    private String billNo;

    @ApiModelProperty("用户id")
    private Integer userId;

    @ApiModelProperty("充电时长")
    private Integer chargeTime;

    @ApiModelProperty("电价")
    private Double electPrice;

    @ApiModelProperty("状态 0 已结算  1未结算")
    private Integer status;

    @ApiModelProperty("总费用 单位:元")
    private Double totalCost;

    @ApiModelProperty("创建时间")
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date createTime;

    @ApiModelProperty("更新时间")
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date updateTime;

}
