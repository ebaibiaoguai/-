package com.tedu.vehicle.pojo.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@ApiModel("围栏管理响应结果")
@Data
public class GeoFenceVO {

    @ApiModelProperty("id")
    private String id;

    @ApiModelProperty("围栏名称")
    private String geoFenceName;

    @ApiModelProperty("围栏类型")
    private String geoFenceType;

    @ApiModelProperty("围栏坐标点")
    private String vertexes;

    @ApiModelProperty("围栏长度")
    private String geoFenceLength;

    @ApiModelProperty("围栏状态")
    private Integer geoFenceState;

    @ApiModelProperty("创建时间")
    private Date createTime;

    @ApiModelProperty("创建人")
     private String createPerson;

    @ApiModelProperty("企业编号")
     private String companyID;

    @ApiModelProperty("服务id")
     private String fence_id;


}
