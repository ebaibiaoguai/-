package com.tedu.vehicle.pojo.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@ApiModel("车辆年检响应结果")
@Data
public class VehicleInspectionVO {

    @ApiModelProperty("id")
    private Integer id;

    @ApiModelProperty("年检证书编号")
    private String inspectionNum;

    @ApiModelProperty(value = "有效期")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date validiryDate;

    @ApiModelProperty(value = "年检年度")
    private Integer inspectionYear;

    @ApiModelProperty(value = "年检时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date inspectionTime;

    @ApiModelProperty(value = "年检项目")
    private String inspectionItem;

    @ApiModelProperty(value = "年检费用")
    private Double inspectionFee;

    @ApiModelProperty(value = "年检地点")
    private String inspectionAddr;

    @ApiModelProperty(value = "年检车辆id")
    private Integer vehicleId;

    @ApiModelProperty(value = "年检车辆品牌")
    private String brand;

    @ApiModelProperty(value = "送检人员id")
    private Integer sender;

    @ApiModelProperty(value = "送检人员名称")
    private String senderName;

    @ApiModelProperty(value = "年检状态")
    private Integer status;

    @ApiModelProperty(value = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    @ApiModelProperty(value = "更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;
}
