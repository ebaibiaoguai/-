package com.tedu.vehicle.web.controller;

import com.tedu.vehicle.common.CommonResult;
import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.pojo.request.queryDto.VehicleInsuranceQueryDTO;
import com.tedu.vehicle.pojo.request.requestDto.VehicleInsuranceRequestDTO;
import com.tedu.vehicle.pojo.vo.VehicleInsuranceVO;
import com.tedu.vehicle.service.VehicleInsuranceService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;

/**
 * 车辆保险控制层
 */
@RestController
@RequestMapping("vehicle/insurance/info")
@Api(tags = "车辆保险管理模块")
public class VehicleInsuranceController {

    @Resource
    VehicleInsuranceService vehicleInsuranceService;

    @ApiOperation("车辆保险新增")
    @PostMapping("/save")
    public CommonResult save(@RequestBody @Valid VehicleInsuranceRequestDTO vehicleInsuranceRequestDTO) {
        vehicleInsuranceService.save(vehicleInsuranceRequestDTO);
        return CommonResult.success();
    }

    @ApiOperation("车辆保险详情")
    @GetMapping("/detail/{id}")
    public CommonResult<VehicleInsuranceVO> save(@PathVariable("id") Integer id) {
        return CommonResult.success(vehicleInsuranceService.detail(id));
    }


    @ApiOperation("根据id删除")
    @DeleteMapping("/delete/{id}")
    public CommonResult delete(@PathVariable("id") Integer id) {
        vehicleInsuranceService.delete(id);
        return CommonResult.success();
    }

    @ApiOperation("车辆保险分页查询")
    @ApiImplicitParams(
            value = {
                    @ApiImplicitParam(name = "vehicleInsuranceQueryDTO", value = "VehicleInsuranceQueryDTO",
                            required = false, dataType = "VehicleInsuranceQueryDTO")
            })
    @GetMapping("/list/{page}/{pageSize}")
    public CommonResult<PaginationResult<VehicleInsuranceVO>> list(@PathVariable("page") Integer page,
                                                                   @PathVariable("pageSize") Integer pageSize,
                                                                   VehicleInsuranceQueryDTO vehicleInsuranceQueryDTO) {
        PaginationResult<VehicleInsuranceVO> paginationResult = vehicleInsuranceService.list(page, pageSize, vehicleInsuranceQueryDTO);
        return CommonResult.success(paginationResult);
    }





    @ApiOperation("车辆保险更新")
    @ApiImplicitParams(
            value = {
                    @ApiImplicitParam(name = "vehicleInspectionRequestDTO", value = "VehicleInspectionRequestDTO",
                            required = false, dataType = "VehicleInspectionRequestDTO")
            })
    @PutMapping("/update/{id}")
    public CommonResult update(@PathVariable("id") Integer id, @RequestBody VehicleInsuranceRequestDTO vehicleInsuranceRequestDTO) {
        vehicleInsuranceService.update(id, vehicleInsuranceRequestDTO);
        return CommonResult.success();
    }


}
