package com.tedu.vehicle.pojo.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@ApiModel("车辆保险响应结果")
@Data
public class VehicleInsuranceVO {

    @ApiModelProperty("id")
    private Integer id;


    @ApiModelProperty(value="保险单号")
    private String policyNum;

    @ApiModelProperty(value="保险公司")
    private String insuranceCompany;

    @ApiModelProperty(value="保险费用")
    private Double insuranceFee;

    @ApiModelProperty(value="投保时间")
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date startTime;

    @ApiModelProperty(value="保险期限")
    private Integer insurancePeriod;

    @ApiModelProperty(value="投保人id")
    private Integer applicantId;

    @ApiModelProperty(value="投保人姓名")
    private String applicantName;

    @ApiModelProperty(value="被保人id")
    private Integer insuredId;

    @ApiModelProperty(value="被保人姓名")
    private String insuredName;

    @ApiModelProperty(value="保险联系人姓名")
    private String contactPerson;

    @ApiModelProperty(value="保险人联系方式")
    private String contactPhone;

    @ApiModelProperty(value="被保车辆id")
    private Integer vehicleId;

    @ApiModelProperty(value="被保车辆品牌")
    private String brand;

    @ApiModelProperty(value="保险类型")
    private Integer insuranceType;

    @ApiModelProperty(value="保险状态")
    private Integer status;

    @ApiModelProperty(value = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    @ApiModelProperty(value = "更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;
}
