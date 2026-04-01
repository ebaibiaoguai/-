package com.tedu.vehicle.pojo.request.queryDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@ApiModel(value = "DictQueryDTO", description = "字典查询参数")
@Data
public class VehicleDictQueryDTO {

    @ApiModelProperty(value = "字典名称")
    private String dictName;

    @ApiModelProperty(value = "字典类型")
    private String dictType;

    @ApiModelProperty(value = "状态 0可用  1不可用")
    private Integer status;

    private List<Integer> statusList;

    //yes==包含自己  no==不包含自己
    private String self;

    private Integer id;

}
