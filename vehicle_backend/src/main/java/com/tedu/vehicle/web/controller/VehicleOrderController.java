package com.tedu.vehicle.web.controller;

import com.tedu.vehicle.common.CommonResult;
import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.pojo.request.queryDto.VehicleOrderQueryDTO;
import com.tedu.vehicle.pojo.vo.VehicleOrderVO;
import com.tedu.vehicle.service.VehicleOrderService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
@RequestMapping("order/basic/info")
@Api(tags = "订单管理模块")
public class VehicleOrderController {

    @Resource
    private VehicleOrderService vehicleOrderService;

    @ApiOperation("订单分页查询")
    @ApiImplicitParams(
            value = {
                    @ApiImplicitParam(name = "orderQueryDTO", value = "OrderQueryDTO",
                            required = false, dataType = "OrderQueryDTO")
            })
    @GetMapping("/list/{page}/{pageSize}")
    public CommonResult list(@PathVariable("page") Integer page,
                             @PathVariable("pageSize") Integer pageSize,
                             VehicleOrderQueryDTO vehicleOrderQueryDTO) {
        PaginationResult<VehicleOrderVO> paginationResult = vehicleOrderService.list(page, pageSize, vehicleOrderQueryDTO);
        return CommonResult.success(paginationResult);
    }

}
