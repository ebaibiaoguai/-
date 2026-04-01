package com.tedu.vehicle.web.controller;


import com.tedu.vehicle.common.CommonResult;
import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.pojo.request.queryDto.VehicleRegistrationQueryDTO;
import com.tedu.vehicle.pojo.request.requestDto.VehicleRegistrationRequestDTO;
import com.tedu.vehicle.pojo.vo.VehicleRegistrationVO;
import com.tedu.vehicle.service.VehicleRegistrationService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;

/**
 * 出入登记控制层
 */
@RestController
@RequestMapping("vehicle/registration/info")
@Api(tags = "调度模块中出入登记管理模块")
public class VehicleRegistrationController {

    @Resource
    VehicleRegistrationService vehicleRegistrationService;

    @ApiOperation("出入登记新增")
    @PostMapping("/save")
    public CommonResult<Void> save(@RequestBody @Valid VehicleRegistrationRequestDTO vehicleRegistrationRequestDTO) {
        vehicleRegistrationService.save(vehicleRegistrationRequestDTO);
        return CommonResult.success();
    }

    @ApiOperation("出入登记根据id删除")
    @DeleteMapping("/delete/{id}")
    public CommonResult<Void> delete(@PathVariable("id") Integer id) {
        vehicleRegistrationService.delete(id);
        return CommonResult.success();
    }

    @ApiOperation("出入登记信息更新")
    @ApiImplicitParams(
            value = {
                    @ApiImplicitParam(name = "vehicleRegistrationRequestDTO", value = "VehicleRegistrationRequestDTO",
                            required = false, dataType = "VehicleRegistrationRequestDTO")
            })
    @PutMapping("/update/{id}")
    public CommonResult<Void> update(@PathVariable("id") Integer id, @RequestBody VehicleRegistrationRequestDTO vehicleRegistrationRequestDTO) {
        vehicleRegistrationService.update(id, vehicleRegistrationRequestDTO);
        return CommonResult.success();
    }

    @ApiOperation("出入登记信息详情")
    @GetMapping("/detail/{id}")
    public CommonResult<VehicleRegistrationVO> save(@PathVariable("id") Integer id) {
        return CommonResult.success(vehicleRegistrationService.detail(id));
    }

    @ApiOperation("出入登记信息分页查询")
    @ApiImplicitParams(
            value = {
                    @ApiImplicitParam(name = "vehicleRegistrationQueryDTO", value = "VehicleRegistrationQueryDTO",
                            required = false, dataType = "VehicleRegistrationQueryDTO")
            })
    @GetMapping("/list/{page}/{pageSize}")
    public CommonResult list(@PathVariable("page") Integer page,
                             @PathVariable("pageSize") Integer pageSize,
                             VehicleRegistrationQueryDTO vehicleRegistrationQueryDTO) {
        PaginationResult<VehicleRegistrationVO> paginationResult = vehicleRegistrationService.list(page, pageSize, vehicleRegistrationQueryDTO);
        return CommonResult.success(paginationResult);
    }

}
