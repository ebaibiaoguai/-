package com.tedu.vehicle.web.controller;


import com.tedu.vehicle.common.CommonResult;
import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.enums.AuditStatusEnum;
import com.tedu.vehicle.enums.ResultCodeEunm;
import com.tedu.vehicle.pojo.request.requestDto.VehicleAuditRequestDTO;
import com.tedu.vehicle.pojo.vo.VehicleRequestAuditVO;
import com.tedu.vehicle.service.VehicleAuditService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * 审核基本信息控制层
 */
@RestController
@RequestMapping("vehicle/Audit/info")
@Api(tags = "调度模块中审核信息模块")
public class VehicleAuditController {

    @Resource
    VehicleAuditService vehicleAuditService;


    @ApiOperation("审核信息分页查询")
    @GetMapping("/list/{auditStatus}/{page}/{pageSize}")
    public CommonResult list(@PathVariable("auditStatus") Integer auditStatus,
                             @PathVariable("page") Integer page,
                             @PathVariable("pageSize") Integer pageSize) {
        if (auditStatus.equals(AuditStatusEnum.USERPENDING.getCode()) || auditStatus.equals(AuditStatusEnum.PENDING.getCode())
                || auditStatus.equals(AuditStatusEnum.APPROVED.getCode()) || auditStatus.equals(AuditStatusEnum.REJECTED.getCode())) {
            PaginationResult<VehicleRequestAuditVO> paginationResult = vehicleAuditService.list(page, pageSize, auditStatus);
            return CommonResult.success(paginationResult);
        } else {
            return CommonResult.failed(ResultCodeEunm.UN_FOUND_AuditStatusEnum.getCode(), ResultCodeEunm.UN_FOUND_AuditStatusEnum.getMessage());
        }
    }


    @ApiOperation("审核功能")
    @PutMapping("/update")
    public CommonResult<Void> update(@RequestBody VehicleAuditRequestDTO vehicleAuditRequestDTO) {
        vehicleAuditService.update(vehicleAuditRequestDTO);
        return CommonResult.success();
    }

}
