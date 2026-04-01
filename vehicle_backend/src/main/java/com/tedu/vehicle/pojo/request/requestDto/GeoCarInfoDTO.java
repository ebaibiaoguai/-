package com.tedu.vehicle.pojo.request.requestDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;
import java.util.Map;

@ApiModel(value = "GeoCarInfoDTO", description = "车辆信息录入")
@Data
public class GeoCarInfoDTO {
    @ApiModelProperty(value = "围栏id")
    private String uid;

    @ApiModelProperty(value = "围栏监控id")
    private String fence_id;

    @ApiModelProperty(value = "车辆信息")
    private List<Map<String,String>> geoFenceCars;


//    @ApiModelProperty(value = "车辆品牌")
//    private String vehiclebrand;
//
//    @ApiModelProperty(value = "车牌号")
//    private String licenseplate;
//
//    @ApiModelProperty(value = "车辆类型")
//    private String carType;


//    @ApiModelProperty(value = "车辆识别码（vin）")
//    private String carTagNum;
//
//    @ApiModelProperty(value = "车辆排量")
//    private String displacement;



//    @ApiModelProperty(value = "多边形围栏形状点")
//    private Map<Double,Double> vertexes;
//
//    @ApiModelProperty(value = "围栏圆心经度")
//    private Double longitude;
//
//    @ApiModelProperty(value = "围栏圆心纬度")
//    private String latitude;
//
//    @ApiModelProperty(value = "围栏半径")
//    private String radius;
//
//    @ApiModelProperty(value = "坐标类型")
//    private String coord_type;

}
