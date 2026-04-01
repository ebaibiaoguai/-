package com.tedu.vehicle.pojo.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@ApiModel(value = "ChargingContractVO", description = "合同返回值")
@Data
public class VehicleChargingContractVO {

    @ApiModelProperty("id")
    private Integer id;

    @ApiModelProperty("合同编号")
    private String contractNo;

    @ApiModelProperty("合同期限")
    private Integer duration;

    @ApiModelProperty("签订时间")
    private Date signTime;

    @ApiModelProperty("服务价格")
    private Double servicePrice;

    @ApiModelProperty("合作甲方企业")
    private String cooperativeA;

    @ApiModelProperty("合作乙方企业")
    private String cooperativeB;

    @ApiModelProperty("联系人姓名")
    private String contactPerson;

    @ApiModelProperty("联系人电话")
    private String contactPhone;

    @ApiModelProperty("电子合同地址")
    private String contractUrl;

    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;

}