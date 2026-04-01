package com.tedu.vehicle.pojo.vo;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel("申请单响应结果")
public class VehicleRequestAuditVO {

    @ApiModelProperty("申请单id")
    private Integer id;

    @ApiModelProperty("申请人ID")
    private Integer userId;

    @ApiModelProperty(value = "申请人昵称")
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

    @ApiModelProperty("审批状态")
    private Integer auditStatus;

    @ApiModelProperty("驾照图片")
    private String imagePath;

    @ApiModelProperty("驳回原因")
    private String rejectionReason;

    @ApiModelProperty("其它备注信息")
    private String remark;

    @ApiModelProperty(value = "审批人id")
    private List<Integer> uId;

    @ApiModelProperty(value = "审批人昵称")
    private String approvalUsername;
//
//    @ApiModelProperty("审批排序")
//    private Integer sort;

}
