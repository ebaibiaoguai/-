package com.tedu.vehicle.pojo.request.requestDto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Date;

@Data
@ApiModel(value = "VehicleInsuranceDTO", description = "车辆保险信息基本参数")
public class VehicleInsuranceRequestDTO {

    @ApiModelProperty(value="保险单号")
    @NotBlank(message = "保险单号不能为空")
    private String policyNum;

    @ApiModelProperty(value="保险公司")
    @NotBlank(message = "保险公司不能为空")
    private String insuranceCompany;

    @ApiModelProperty(value="保险费用")
    @NotNull(message = "保险费用不能为空")
    private Double insuranceFee;

    @ApiModelProperty(value="投保时间")
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    @NotNull(message = "投保时间不能为空")
    private Date startTime;

    @ApiModelProperty(value="保险期限")
    @NotNull(message = "保险期限不能为空")
    private Integer insurancePeriod;

    @ApiModelProperty(value="投保人id")
    @NotNull(message = "投保人id不能为空")
    private Integer applicantId;

    @ApiModelProperty(value="被保人id")
    @NotNull(message = "被保人id不能为空")
    private Integer insuredId;

    @ApiModelProperty(value="保险联系人姓名")
    @NotBlank(message = "保险联系人不能为空")
    private String contactPerson;

    @ApiModelProperty(value="保险人联系方式")
    @NotBlank(message = "保险人联系方式不能为空")
    private String contactPhone;

    @ApiModelProperty(value="被保车辆id")
    @NotNull(message = "被保车辆id不能为空")
    private Integer vehicleId;

    @ApiModelProperty(value="保险类型")
    @NotNull(message = "保险类型不能为空")
    private Integer insuranceType;

    @ApiModelProperty(value="保险状态")
    @NotNull(message = "保险状态不能为空")
    private Integer status;



}