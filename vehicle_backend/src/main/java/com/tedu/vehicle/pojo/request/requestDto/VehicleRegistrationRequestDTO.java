package com.tedu.vehicle.pojo.request.requestDto;


import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Date;

@ApiModel(value = "VehicleRegistrationRequestDTO", description = "出入登记请求参数")
@Data
public class VehicleRegistrationRequestDTO {

    @ApiModelProperty(value = "车牌号")
    @NotBlank(message = "车牌号不能为空")
    private String license;


    @ApiModelProperty(value = "登记时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @NotNull(message = "登记时间不能为空")
    private Date exitTime;

    @ApiModelProperty(value = "登记地点")
    @NotBlank(message = "登记地点不能为空")
    private String address;

    @ApiModelProperty(value = "进出类型")
    @NotBlank(message = "进出类型不能为空")
    private String inOutType;

}
