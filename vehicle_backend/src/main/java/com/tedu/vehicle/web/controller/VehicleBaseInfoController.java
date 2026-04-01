package com.tedu.vehicle.web.controller;

import com.tedu.vehicle.common.CommonResult;
import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.pojo.request.queryDto.VehicleBaseInfoQueryDTO;
import com.tedu.vehicle.pojo.request.requestDto.VehicleBaseInfoRequestDTO;
import com.tedu.vehicle.pojo.vo.VehicleVO;
import com.tedu.vehicle.service.VehicleBaseInfoService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * 车辆管理基本信息控制层
 */
@RestController
@RequestMapping("vehicle/basic/info")
@Api(tags = "车辆基本信息模块")
public class VehicleBaseInfoController {

    @Resource
    private VehicleBaseInfoService vehicleBaseInfoService;

    @ApiOperation("车辆基本信息分页查询")
    @ApiImplicitParams(
            value = {
                    @ApiImplicitParam(name = "vehicleQueryDTO", value = "VehicleQueryDTO",
                            required = false, dataType = "VehicleQueryDTO")
            })
    @GetMapping("/list/{page}/{pageSize}")
    public CommonResult list(@PathVariable("page") Integer page,
                             @PathVariable("pageSize") Integer pageSize,
                             VehicleBaseInfoQueryDTO vehicleBaseInfoQueryDTO) {
        PaginationResult<VehicleVO> paginationResult = vehicleBaseInfoService.list(page, pageSize, vehicleBaseInfoQueryDTO);
        return CommonResult.success(paginationResult);
    }

    @ApiOperation("提供给围栏车辆查询")
    @ApiImplicitParams(
            value = {
                    @ApiImplicitParam(name = "vehicleQueryDTO", value = "VehicleQueryDTO",
                            required = false, dataType = "VehicleQueryDTO")
            })
    @GetMapping("/geoList/{page}/{pageSize}")
    public CommonResult geoList(@PathVariable("page") Integer page,
                             @PathVariable("pageSize") Integer pageSize,
                             String  vehicleType) {
        PaginationResult<VehicleVO> paginationResult = vehicleBaseInfoService.geoList(page, pageSize, vehicleType);
        return CommonResult.success(paginationResult);
    }

    @ApiOperation("车辆基本信息详情")
    @GetMapping("/detail/{id}")
    public CommonResult<VehicleVO> save(@PathVariable("id") Integer id) {
        return CommonResult.success(vehicleBaseInfoService.detail(id));
    }

    @ApiOperation("车辆基本信息新增")
    @PostMapping("/save")
    public CommonResult save(@RequestBody VehicleBaseInfoRequestDTO vehicleBaseInfoRequestDTO) {
        vehicleBaseInfoService.save(vehicleBaseInfoRequestDTO);
        return CommonResult.success();
    }

    @ApiOperation("根据id删除")
    @DeleteMapping("/delete/{id}")
    public CommonResult delete(@PathVariable("id") Integer id) {
        vehicleBaseInfoService.delete(id);
        return CommonResult.success();
    }

    @ApiOperation("车辆基本信息更新")
    @ApiImplicitParams(
            value = {
                    @ApiImplicitParam(name = "vehicleRequestDTO", value = "VehicleRequestDTO",
                            required = false, dataType = "VehicleRequestDTO")
            })
    @PutMapping("/update/{id}")
    public CommonResult update(@PathVariable("id") Integer id, @RequestBody VehicleBaseInfoRequestDTO vehicleBaseInfoRequestDTO) {
        vehicleBaseInfoService.update(id, vehicleBaseInfoRequestDTO);
        return CommonResult.success();
    }


    @ApiOperation("单个或批量还车")
    @PostMapping("/return")
    public CommonResult returnCar(@RequestBody List<Integer> idList) {
        vehicleBaseInfoService.returnCar(idList);
        return CommonResult.success();
    }


}
