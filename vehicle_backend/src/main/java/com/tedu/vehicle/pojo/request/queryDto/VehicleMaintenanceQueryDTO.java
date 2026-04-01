package com.tedu.vehicle.pojo.request.queryDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(value = "VehicleMaintenanceQueryDTO", description = "车辆维修信息查询参数")
public class VehicleMaintenanceQueryDTO {

    @ApiModelProperty(value = "维修项目")
    private String maintenanceItem;

    @ApiModelProperty(value = "维修车辆id")
    private Integer vehicleId;

    @ApiModelProperty(value = "送修人")
    private String maintenancePerson;

    @ApiModelProperty(value = "车辆牌号")
    private String license;
}
