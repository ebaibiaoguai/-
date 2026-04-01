package com.tedu.vehicle.pojo.request.queryDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@ApiModel(value = "GeoFenceQueryDto", description = "围栏查询参数")
@Data
public class GeoFenceQueryDto {

    @ApiModelProperty(value="围栏名称")
    private String geoFenceName;

    @ApiModelProperty(value="围栏类型")
    private String geoFenceType;

    @ApiModelProperty(value="围栏状态")
    private String geoFenceState;

}
