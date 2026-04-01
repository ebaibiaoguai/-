package com.tedu.vehicle.pojo.request.requestDto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@ApiModel(value = "VehicleMaintenanceRequestDTO", description = "车辆维修信息请求参数")
@Data
public class VehicleMaintenanceRequestDTO {

    @ApiModelProperty(value="维修项目")
    private String maintenanceItem;

    @ApiModelProperty(value="维修车辆id")
    private Integer vehicleId;

    @ApiModelProperty(value="维修人")
    private String maintenancePerson;

    @ApiModelProperty(value="维修地点")
    private String maintenanceAddr;

    @ApiModelProperty(value="维修时间")
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date maintenanceTime;

    @ApiModelProperty(value="维修费用")
    private Double maintenanceFee;

    @ApiModelProperty(value="维修情况")
    private String maintenanceStatus;

    @ApiModelProperty(value="维修材料")
    private String maintenanceMaterial;

    @ApiModelProperty(value="送修人员id")
    private Integer sender;


}
