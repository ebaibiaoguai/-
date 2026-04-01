package com.tedu.vehicle.common;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@ApiModel("分页结构封装数据结构")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaginationResult<T> {

    @ApiModelProperty("总条数")
    private long total;

    @ApiModelProperty("分页数据")
    private List<T> list;
}
