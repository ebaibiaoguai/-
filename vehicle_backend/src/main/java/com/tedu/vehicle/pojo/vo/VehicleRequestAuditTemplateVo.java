package com.tedu.vehicle.pojo.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel("申请单模板响应结果")
public class VehicleRequestAuditTemplateVo {
    @ApiModelProperty("申请人ID")
    private Integer userId;

    @ApiModelProperty("驾照图片")
    private String imagePath;

    @ApiModelProperty("出车原因")
    private String reason;

    @ApiModelProperty("出发地点")
    private String departureAddr;

    @ApiModelProperty("目的地点")
    private String destinationAddr;

    @ApiModelProperty("开始时间")
    private Date startTime;

    @ApiModelProperty("结束时间")
    private Date endTime;

    @ApiModelProperty("备注")
    private String remark;

    @ApiModelProperty(value = "审批人id")
    private List<Integer> uId;


}
