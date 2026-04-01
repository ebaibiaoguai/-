package com.tedu.vehicle.pojo.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@ApiModel("围栏管理响应结果")
@Data
public class WarningRecordVO {

    @ApiModelProperty("id")
    private Integer id;

    @ApiModelProperty("告警类型")
    private String alarmType;

    @ApiModelProperty("触发时间")
    private String alarmTime;

    @ApiModelProperty("告警位置")
    private String alarmLocation;

    @ApiModelProperty("告警地点")
    private String alarmPlace;

    @ApiModelProperty("告警设备")
    private String alarmDevice;

    @ApiModelProperty("围栏编号")
    private String geoFenceNo;

    @ApiModelProperty("围栏名称")
    private String geoFenceName;

    @ApiModelProperty("围栏坐标")
    private String geoFenceCoordinate;

    @ApiModelProperty("车辆牌照")
    private String vehicleNo;

    @ApiModelProperty("司机")
    private String driver;

    @ApiModelProperty("告警级别")
    private Integer alarmLevel;

    @ApiModelProperty("处理方式")
    private String handleMethod;

}
