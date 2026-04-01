package com.tedu.vehicle.web.controller;


import com.tedu.vehicle.common.CommonResult;
import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.pojo.request.queryDto.VehicleAllocationQueryDTO;
import com.tedu.vehicle.pojo.vo.VehicleAllocationVO;
import com.tedu.vehicle.service.VehicleAllocationService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * 分配车辆基本信息控制层
 */
@RestController
@RequestMapping("vehicle/allocation/info")
@Api(tags = "调度模块中分配车辆信息模块")
public class VehicleAllocationController {


    @Resource
    VehicleAllocationService vehicleAllocationService;


    @ApiOperation("分配车辆信息分页查询")
    @GetMapping("/list/{page}/{pageSize}")
    @ApiImplicitParams(
            value = {
                    @ApiImplicitParam(name = "vehicleAllocationQueryDTO", value = "VehicleAllocationQueryDTO",
                            required = false, dataType = "VehicleAllocationQueryDTO")
            })
    public CommonResult list(@PathVariable("page") Integer page,
                             @PathVariable("pageSize") Integer pageSize,
                             VehicleAllocationQueryDTO vehicleAllocationQueryDTO
    ) {
        PaginationResult<VehicleAllocationVO> paginationResult = vehicleAllocationService.list(page, pageSize, vehicleAllocationQueryDTO);
        return CommonResult.success(paginationResult);
    }

    @ApiOperation("分配车辆信息")
    @PutMapping("/update/{id}/{vehicleId}")
    public CommonResult<Void> update(@PathVariable("id") Integer id,
                               @PathVariable("vehicleId") Integer vehicleId) {
        vehicleAllocationService.update(id, vehicleId);
        return CommonResult.success();
    }

    @ApiOperation("分配车辆信息详情")
    @GetMapping("/detail/{id}")
    public CommonResult<VehicleAllocationVO> save(@PathVariable("id") Integer id) {
        return CommonResult.success(vehicleAllocationService.detail(id));
    }
}
