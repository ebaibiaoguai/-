package com.tedu.vehicle.web.controller;


import com.tedu.vehicle.common.CommonResult;
import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.pojo.request.queryDto.VehicleRequestAuditQueryDTO;
import com.tedu.vehicle.pojo.request.requestDto.VehicleRequestAuditRequestDTO;
import com.tedu.vehicle.pojo.vo.VehicleRequestAuditTemplateVo;
import com.tedu.vehicle.pojo.vo.VehicleRequestAuditVO;
import com.tedu.vehicle.service.VehicleRequestAuditService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.ArrayList;
import java.util.List;

/**
 * 申请单基本信息控制层
 */
@RestController
@RequestMapping("vehicle/requestAudit/info")
@Api(tags = "调度模块中申请单基本信息模块")
public class VehicleRequestAuditController {

    @Resource
    VehicleRequestAuditService vehicleRequestAuditService;

    @ApiOperation("申请用车模板详情")
    @GetMapping("/template/list")
    public CommonResult template() {
        List<VehicleRequestAuditTemplateVo> vehicleRequestAuditTemplate = new ArrayList<>();
        VehicleRequestAuditTemplateVo vehicleRequestAuditTemplateVo = new VehicleRequestAuditTemplateVo();
        vehicleRequestAuditTemplate.add(vehicleRequestAuditTemplateVo);
        vehicleRequestAuditTemplate.add(vehicleRequestAuditTemplateVo);
        return CommonResult.success(vehicleRequestAuditTemplate);
    }

    @ApiOperation("申请单新增详情")
    @PostMapping("/save")
    public CommonResult<Void> save(@RequestBody @Valid VehicleRequestAuditRequestDTO vehicleRequestAuditRequestDTO) {
        vehicleRequestAuditService.save(vehicleRequestAuditRequestDTO);
        return CommonResult.success();
    }

    @ApiOperation("申请单信息更新")
    @ApiImplicitParams(
            value = {
                    @ApiImplicitParam(name = "vehicleRequestAuditRequestDTO", value = "VehicleRequestAuditRequestDTO",
                            required = false, dataType = "VehicleRequestAuditRequestDTO")
            })
    @PutMapping("/update/{id}")
    public CommonResult<Void> update(@PathVariable("id") Integer id, @RequestBody VehicleRequestAuditRequestDTO vehicleRequestAuditRequestDTO) {
        vehicleRequestAuditService.update(id, vehicleRequestAuditRequestDTO);
        return CommonResult.success();
    }

    @ApiOperation("申请单信息详情")
    @GetMapping("/detail/{id}")
    public CommonResult<VehicleRequestAuditVO> save(@PathVariable("id") Integer id) {
        return CommonResult.success(vehicleRequestAuditService.detail(id));
    }


    @ApiOperation("单个或批量撤销")
    @DeleteMapping("/revoke")
    public CommonResult revoke(@RequestBody List<Integer> idList) {
        vehicleRequestAuditService.revoke(idList);
        return CommonResult.success();
    }


    @ApiOperation("申请单信息分页查询")
    @ApiImplicitParams(
            value = {
                    @ApiImplicitParam(name = "vehicleRequestAuditQueryDTO", value = "VehicleRequestAuditQueryDTO",
                            required = false, dataType = "VehicleRequestAuditQueryDTO")
            })
    @GetMapping("/list/{page}/{pageSize}")
    public CommonResult list(@PathVariable("page") Integer page,
                             @PathVariable("pageSize") Integer pageSize,
                             VehicleRequestAuditQueryDTO vehicleRequestAuditQueryDTO) {
        PaginationResult<VehicleRequestAuditVO> paginationResult = vehicleRequestAuditService.list(page, pageSize, vehicleRequestAuditQueryDTO);
        return CommonResult.success(paginationResult);
    }
}
