package com.tedu.vehicle.pojo.request.queryDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@ApiModel(value = "GeoFenceCarQueryDto", description = "围栏车辆查询参数")
@Data
public class GeoFenceCarQueryDto {

    @ApiModelProperty(value="围栏id")
    private String id;

    @ApiModelProperty(value="车辆类型")
    private String vehicleType;


}
