package com.tedu.vehicle.web.controller;

import com.tedu.vehicle.common.CommonResult;
import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.pojo.request.queryDto.VehicleDictQueryDTO;
import com.tedu.vehicle.pojo.request.requestDto.VehicleDictRequestDTO;
import com.tedu.vehicle.pojo.vo.VehicleDictVO;
import com.tedu.vehicle.service.VehicleDictService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * 字典基本信息控制层
 */
@RestController
@RequestMapping("dict/basic/info")
@Api(tags = "字典基本信息模块")
public class VehicleDictController {

    @Resource
    private VehicleDictService vehicleDictService;

    @ApiOperation("字典基本信息分页查询")
    @ApiImplicitParams(
            value = {
                    @ApiImplicitParam(name = "dictQueryDTO", value = "DictQueryDTO",
                            required = false, dataType = "DictQueryDTO")
            })
    @GetMapping("/list/{page}/{pageSize}")
    public CommonResult list(@PathVariable("page") Integer page,
                             @PathVariable("pageSize") Integer pageSize,
                             VehicleDictQueryDTO vehicleDictQueryDTO) {
        PaginationResult<VehicleDictVO> paginationResult = vehicleDictService.list(page, pageSize, vehicleDictQueryDTO);
        return CommonResult.success(paginationResult);
    }


    @ApiOperation("字典基本信息详情")
    @GetMapping("/detail/{id}")
    public CommonResult<VehicleDictVO> save(@PathVariable("id") Integer id) {
        return CommonResult.success(vehicleDictService.detail(id));
    }

    @ApiOperation("字典基本信息新增")
    @PostMapping("/save")
    public CommonResult save(@RequestBody VehicleDictRequestDTO vehicleDictRequestDTO) {
        vehicleDictService.save(vehicleDictRequestDTO);
        return CommonResult.success();
    }

    @ApiOperation("根据id删除")
    @DeleteMapping("/delete/{id}")
    public CommonResult delete(@PathVariable("id") Integer id) {
        vehicleDictService.delete(id);
        return CommonResult.success();
    }

    @ApiOperation("字典基本信息更新")
    @ApiImplicitParams(
            value = {
                    @ApiImplicitParam(name = "dictRequestDTO", value = "DictRequestDTO",
                            required = false, dataType = "DictRequestDTO")
            })
    @PutMapping("/update/{id}")
    public CommonResult update(@PathVariable("id") Integer id, @RequestBody VehicleDictRequestDTO vehicleDictRequestDTO) {
        vehicleDictService.update(id, vehicleDictRequestDTO);
        return CommonResult.success();
    }
}
