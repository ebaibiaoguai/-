package com.tedu.vehicle.pojo.request.requestDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@ApiModel(value = "DictItemRequestDTO", description = "字典数据基础信息请求参数")
@Data
public class VehicleDictItemRequestDTO {

    @ApiModelProperty(value = "字典id")
    private Integer dictId;

    @ApiModelProperty(value = "显示标签")
    private String label;

    @ApiModelProperty(value = "字典值")
    private String dictValue;

    @ApiModelProperty(value = "排序")
    private Integer sort;

    @ApiModelProperty(value = "状态 0可用  1不可用")
    private Integer status;

    @ApiModelProperty(value = "备注")
    private String remark;

}
