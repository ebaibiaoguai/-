package com.tedu.vehicle.web.controller;

import com.tedu.vehicle.common.CommonResult;
import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.pojo.request.queryDto.VehicleInspectionQueryDTO;
import com.tedu.vehicle.pojo.request.requestDto.VehicleInspectionRequestDTO;
import com.tedu.vehicle.pojo.vo.VehicleInspectionVO;
import com.tedu.vehicle.service.VehicleInspectionService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * 车辆年检控制层
 */
@RestController
@RequestMapping("vehicle/inspection/info")
@Api(tags = "车辆年检管理模块")
public class VehicleInspectionController {

    @Resource
    VehicleInspectionService vehicleInspectionService;

    @ApiOperation("车辆年检分页查询")
    @ApiImplicitParams(
            value = {
                    @ApiImplicitParam(name = "vehicleInspectionQueryDTO", value = "VehicleInspectionQueryDTO",
                            required = false, dataType = "VehicleInspectionQueryDTO")
            })
    @GetMapping("/list/{page}/{pageSize}")
    public CommonResult<PaginationResult<VehicleInspectionVO>> list(@PathVariable("page") Integer page,
                                                                    @PathVariable("pageSize") Integer pageSize,
                                                                    VehicleInspectionQueryDTO vehicleInspectionQueryDTO) {
        PaginationResult<VehicleInspectionVO> paginationResult = vehicleInspectionService.list(page, pageSize, vehicleInspectionQueryDTO);
        return CommonResult.success(paginationResult);
    }


    @ApiOperation("车辆年检详情")
    @GetMapping("/detail/{id}")
    public CommonResult<VehicleInspectionVO> save(@PathVariable("id") Integer id) {
        return CommonResult.success(vehicleInspectionService.detail(id));
    }

    @ApiOperation("车辆年检新增")
    @PostMapping("/save")
    public CommonResult save(@RequestBody VehicleInspectionRequestDTO vehicleInspectionRequestDTO) {
        vehicleInspectionService.save(vehicleInspectionRequestDTO);
        return CommonResult.success();
    }

    @ApiOperation("根据id删除")
    @DeleteMapping("/delete/{id}")
    public CommonResult delete(@PathVariable("id") Integer id) {
        vehicleInspectionService.delete(id);
        return CommonResult.success();
    }

    @ApiOperation("年检基本信息更新")
    @ApiImplicitParams(
            value = {
                    @ApiImplicitParam(name = "vehicleInspectionRequestDTO", value = "VehicleInspectionRequestDTO",
                            required = false, dataType = "VehicleInspectionRequestDTO")
            })
    @PutMapping("/update/{id}")
    public CommonResult update(@PathVariable("id") Integer id, @RequestBody VehicleInspectionRequestDTO vehicleInspectionRequestDTO) {
        vehicleInspectionService.update(id, vehicleInspectionRequestDTO);
        return CommonResult.success();
    }


}
