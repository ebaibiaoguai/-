package com.tedu.vehicle.pojo.request.queryDto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(value = "UserQueryDTO", description = "用户查询参数")
public class VehicleUserQueryDTO {

    @ApiModelProperty(value = "手机号")
    private String phone;

    @ApiModelProperty(value = "密码")
    private String password;

    @ApiModelProperty(value = "昵称")
    private String username;

    @ApiModelProperty(value = "用户状态")
    private Byte status;

    @ApiModelProperty(value = "用户角色")
    private Byte userRole;
}
