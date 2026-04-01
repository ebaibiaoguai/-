package com.tedu.vehicle.pojo.request.queryDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@ApiModel(value = "VehicleQueryDTO", description = "车辆基本信息查询参数")
@Data
public class VehicleBaseInfoQueryDTO {
    @ApiModelProperty(value="车辆品牌")
    private String brand;

    @ApiModelProperty(value="车辆识别码")
    private String identificationCode;
}
