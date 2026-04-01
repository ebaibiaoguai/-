package com.tedu.vehicle.pojo.request.queryDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@ApiModel(value = "VehicleInspectionQueryDTO", description = "车辆年检查询参数")
@Data
public class VehicleInspectionQueryDTO {

    @ApiModelProperty(value="年检证书编号")
    private String inspectionNum;

    @ApiModelProperty(value="年检状态")
    private Integer status;

    @ApiModelProperty(value="年检地点")
    private Integer inspectionAddr;

    @ApiModelProperty(value="车牌号")
    private String license;

    private List<Integer> statusList;


}
