package com.tedu.vehicle.pojo.request.queryDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@ApiModel(value = "VehicleInsuranceQueryDTO", description = "车辆保险查询参数")
@Data
public class VehicleInsuranceQueryDTO {

    @ApiModelProperty(value="保险公司")
    private String insuranceCompany;

    @ApiModelProperty(value="保险状态")
    private Integer status;

    private List<Integer> statusList;

    @ApiModelProperty(value="投保人")
    private String applicantName;


}
