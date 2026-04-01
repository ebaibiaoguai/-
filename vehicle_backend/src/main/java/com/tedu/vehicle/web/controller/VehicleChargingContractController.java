package com.tedu.vehicle.web.controller;

import com.tedu.vehicle.common.CommonResult;
import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.pojo.request.queryDto.VehicleChargingContractQueryDTO;
import com.tedu.vehicle.pojo.vo.VehicleChargingContractVO;
import com.tedu.vehicle.service.VehicleChargingContractService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * 合同基本信息控制层
 */
@RestController
@RequestMapping("contract/basic/info")
@Api(tags = "合同信息模块")
public class VehicleChargingContractController {

    @Resource
    /**
     * hehghewa dsqf a
     */
    private VehicleChargingContractService vehicleChargingContractService;

    @ApiOperation("合同基本信息分页查询")
    @ApiImplicitParams(
            value = {
                    @ApiImplicitParam(name = "chargingContractQueryDTO", value = "ChargingContractQueryDTO",
                            required = false, dataType = "ChargingContractQueryDTO")
            })
    @GetMapping("/list/{page}/{pageSize}")
    public CommonResult list(@PathVariable("page") Integer page,
                             @PathVariable("pageSize") Integer pageSize,
                             VehicleChargingContractQueryDTO vehicleChargingContractQueryDTO) {
        PaginationResult<VehicleChargingContractVO> paginationResult = vehicleChargingContractService.list(page, pageSize, vehicleChargingContractQueryDTO);
        return CommonResult.success(paginationResult);
    }

}
