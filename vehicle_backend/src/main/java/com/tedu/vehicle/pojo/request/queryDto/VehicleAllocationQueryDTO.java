package com.tedu.vehicle.pojo.request.queryDto;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(value = "VehicleAllocationQueryDTO", description = "分配用车查询参数")
public class VehicleAllocationQueryDTO {

    @ApiModelProperty(value="申请单状态" ,required = true)
    private Integer auditStatus;

    @ApiModelProperty(value="申请人" ,required = false)
    private String username;

    @ApiModelProperty(value="申请人Id" ,required = false)
    private List<Integer> idList;

}
