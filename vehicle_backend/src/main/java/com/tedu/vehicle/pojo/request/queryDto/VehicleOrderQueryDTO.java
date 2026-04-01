package com.tedu.vehicle.pojo.request.queryDto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@ApiModel(value = "OrderQueryDTO", description = "订单查询参数")
@Data
public class VehicleOrderQueryDTO {

    @ApiModelProperty(value="订单开始时间")
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date startTime;

    @ApiModelProperty(value="订单结束时间")
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date endTime;

    private List<Integer> statusList;

    @ApiModelProperty(value="状态 0==已结算  1==未结算")
    private Integer status;


}
