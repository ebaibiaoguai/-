package com.tedu.vehicle.pojo.request.requestDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;


import java.util.Map;

@ApiModel(value = "GeoInsetDTO", description = "地理围栏录入")
@Data
public class GeoInsetDTO {

    @ApiModelProperty(value = "围栏uid")
    private String uid;

    @ApiModelProperty(value = "围栏名称")
    private String geoFenceName;

    @ApiModelProperty(value = "围栏状态")
    private String geoFenceState;

    @ApiModelProperty(value = "车辆信息")
    private Map<String,String> geoFenceCars;

    @ApiModelProperty(value = "传入类型")
    private String geoFenceType;

    @ApiModelProperty(value = "多边形围栏形状点")
    private String vertexes;

    @ApiModelProperty(value = "围栏圆心经度")
    private Double longitude;

    @ApiModelProperty(value = "围栏圆心纬度")
    private String latitude;

    @ApiModelProperty(value = "围栏半径")
    private String radius;



}
