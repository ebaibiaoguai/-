package com.tedu.vehicle.pojo.request.requestDto;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(value = "VehicleAuditRequestDTO", description = "审批信息请求参数")
public class VehicleAuditRequestDTO {

    @ApiModelProperty(value = "申请单id")
    private Integer id;


    @ApiModelProperty(value = "审批状态")
    private Integer auditStatus;

    @ApiModelProperty(value = "驳回原因")
    private String rejectionReason;
}
