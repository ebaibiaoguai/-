package com.tedu.vehicle.pojo.request.requestDto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@ApiModel(value = "VehicleRequestDTO", description = "车辆基础信息请求参数")
@Data
public class VehicleBaseInfoRequestDTO {

    @ApiModelProperty(value = "车辆品牌")
    private String brand;

    @ApiModelProperty(value = "车辆牌号")
    private String license;

    @ApiModelProperty(value = "车辆型号")
    private String model;

    @ApiModelProperty(value = "车辆识别码")
    private String identificationCode;

    @ApiModelProperty(value = "车辆排量")
    private String vehicleDisplacement;

    @ApiModelProperty(value = "车辆类型")
    private String vehicleType;

    @ApiModelProperty(value = "车辆颜色")
    private String color;

    @ApiModelProperty(value = "里程数")
    private Double kilometres;

    @ApiModelProperty(value = "上牌时间",dataType = "String",example = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date registrationTime;

    @ApiModelProperty(value = "购买时间",dataType = "String",example = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date buyTime;

    @ApiModelProperty(value = "购买价格")
    private Double buyMoney;

    @ApiModelProperty(value = "电池类型")
    private String batteryType;

}
