package com.tedu.vehicle.pojo.request.queryDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@ApiModel(value = "DictItemQueryDTO", description = "字典数据查询参数")
@Data
public class VehicleDictItemQueryDTO {

    @ApiModelProperty(value = "显示标签")
    private String label;

    @ApiModelProperty(value = "状态 0可用  1不可用")
    private Integer status;

    private List<Integer> statusList;

    private Integer dictId;

    private String dictValue;

    private String self;

    private Integer id;

}
