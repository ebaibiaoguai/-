package com.tedu.vehicle.web.controller;

import com.tedu.vehicle.common.CommonResult;
import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.pojo.request.queryDto.WarningRecordQueryDto;
import com.tedu.vehicle.pojo.vo.WarningRecordVO;
import com.tedu.vehicle.service.WarningRecordService;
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
@RequestMapping("/warning")
@Api(tags = "告警记录")
public class WarningRecordController {
    @Resource
    public WarningRecordService warningRecordService;
    @ApiOperation("告警记录信息分页查询")
    @ApiImplicitParams(
            value = {
                    @ApiImplicitParam(name = "warningRecordQueryDto", value = "WarningRecordQueryDto",
                            required = false, dataType = "WarningRecordQueryDto")
            })
    @GetMapping("/list/{page}/{pageSize}")
    public CommonResult list(@PathVariable("page") Integer page,
                             @PathVariable("pageSize") Integer pageSize,
                             WarningRecordQueryDto warningRecordQueryDto) {
        PaginationResult<WarningRecordVO> paginationResult = warningRecordService.list(page, pageSize, warningRecordQueryDto);
        return CommonResult.success(paginationResult);
    }


}
