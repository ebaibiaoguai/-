package com.tedu.vehicle.pojo.request.requestDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@ApiModel(value = "DictRequestDTO", description = "字典基础信息请求参数")
@Data
public class VehicleDictRequestDTO {


    @ApiModelProperty(value = "字典名称")
    private String dictName;

    @ApiModelProperty(value = "字典类型")
    private String dictType;

    @ApiModelProperty(value = "状态 0可用  1不可用")
    private Integer status;

    @ApiModelProperty(value = "备注")
    private String remark;

}
