package com.tedu.vehicle.pojo.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel("出入登记响应结果")
public class VehicleRegistrationVO {

    @ApiModelProperty(value = "ID")
    private Integer id;

    @ApiModelProperty(value = "车牌号")
    private String license;

    @ApiModelProperty(value = "申请人")
    private String username;

    @ApiModelProperty(value = "登记时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date exitTime;

    @ApiModelProperty(value = "登记地点")
    private String address;

    @ApiModelProperty(value = "进出类型")
    private String inOutType;

    @ApiModelProperty(value = "备注")
    private String remark;
}
