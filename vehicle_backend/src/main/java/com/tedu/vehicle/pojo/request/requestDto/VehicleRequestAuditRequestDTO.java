package com.tedu.vehicle.pojo.request.requestDto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.Date;
import java.util.List;

@ApiModel(value = "VehicleRequestAuditRequestDTO", description = "申请单请求参数")
@Data
public class VehicleRequestAuditRequestDTO {

    @ApiModelProperty(value = "申请人id")
    @NotNull(message = "申请人id不能为空")
    private Integer userId;


    @ApiModelProperty(value = "驾照图片")
    @NotBlank(message = "驾照图片不能为空")
    private String imagePath;


    @ApiModelProperty(value = "申请原因")
    @NotBlank(message = "申请原因不能为空")
    private String reason;

    @ApiModelProperty(value = "出发点")
    @NotBlank(message = "出发点不能为空")
    private String departureAddr;

    @ApiModelProperty(value = "目的地")
    @NotBlank(message = "目的地不能为空")
    private String destinationAddr;

    @ApiModelProperty(value = "开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @NotNull(message = "开始时间不能为空")
    private Date startTime;

    @ApiModelProperty(value = "结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @NotNull(message = "结束时间不能为空")
    private Date endTime;

    @ApiModelProperty(value = "备注")
    private String remark;

    @ApiModelProperty(value = "审批人id")
    @NotEmpty(message = "审批人id")
    private List<Integer> uId;

}
