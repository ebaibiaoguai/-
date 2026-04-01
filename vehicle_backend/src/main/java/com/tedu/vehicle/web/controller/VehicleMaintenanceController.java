package com.tedu.vehicle.web.controller;

import com.tedu.vehicle.common.CommonResult;
import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.pojo.request.queryDto.VehicleMaintenanceQueryDTO;
import com.tedu.vehicle.pojo.request.requestDto.VehicleMaintenanceRequestDTO;
import com.tedu.vehicle.pojo.vo.VehicleMaintenanceVO;
import com.tedu.vehicle.service.VehicleMaintenanceService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * 车辆维修控制层
 */
@RestController
@RequestMapping("vehicle/maintenance/info")
@Api(tags = "车辆维修息管理模块")
public class VehicleMaintenanceController {

    @Resource
    VehicleMaintenanceService vehicleMaintenanceService;

    @ApiOperation("车辆维修分页查询")
    @ApiImplicitParams(
            value = {
                    @ApiImplicitParam(name = "vehicleMaintenanceQueryDTO", value = "VehicleMaintenanceQueryDTO",
                            required = false, dataType = "VehicleMaintenanceQueryDTO")
            })
    @GetMapping("/list/{page}/{pageSize}")
    public CommonResult list(@PathVariable("page") Integer page,
                             @PathVariable("pageSize") Integer pageSize,
                             VehicleMaintenanceQueryDTO vehicleMaintenanceQueryDTO) {
        PaginationResult<VehicleMaintenanceVO> paginationResult = vehicleMaintenanceService.list(page, pageSize, vehicleMaintenanceQueryDTO);
        return CommonResult.success(paginationResult);
    }


    @ApiOperation("车辆维修详情")
    @GetMapping("/detail/{id}")
    public CommonResult<VehicleMaintenanceVO> save(@PathVariable("id") Integer id) {
        return CommonResult.success(vehicleMaintenanceService.detail(id));
    }

    @ApiOperation("车辆维修新增")
    @PostMapping("/save")
    public CommonResult save(@RequestBody VehicleMaintenanceRequestDTO vehicleMaintenanceRequestDTO) {
        vehicleMaintenanceService.save(vehicleMaintenanceRequestDTO);
        return CommonResult.success();
    }

    @ApiOperation("根据id删除")
    @DeleteMapping("/delete/{id}")
    public CommonResult delete(@PathVariable("id") Integer id) {
        vehicleMaintenanceService.delete(id);
        return CommonResult.success();
    }


    @ApiOperation("车辆维修信息更新")
    @ApiImplicitParams(
            value = {
                    @ApiImplicitParam(name = "vehicleMaintenanceRequestDTO", value = "VehicleMaintenanceRequestDTO",
                            required = false, dataType = "VehicleMaintenanceRequestDTO")
            })
    @PutMapping("/update/{id}")
    public CommonResult update(@PathVariable("id") Integer id, @RequestBody VehicleMaintenanceRequestDTO vehicleMaintenanceRequestDTO) {
        vehicleMaintenanceService.update(id, vehicleMaintenanceRequestDTO);
        return CommonResult.success();
    }


}
