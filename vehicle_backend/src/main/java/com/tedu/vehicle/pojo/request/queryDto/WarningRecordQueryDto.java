package com.tedu.vehicle.pojo.request.queryDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@ApiModel(value = "WarningRecordQueryDto", description = "告警记录查询参数")
@Data
public class WarningRecordQueryDto {

    @ApiModelProperty(value="司机名称")
    private String  drivers ;

    @ApiModelProperty(value="告警类型")
    private String warningType;

}
