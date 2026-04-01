package com.tedu.vehicle.web.controller;

import com.tedu.vehicle.common.CommonResult;
import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.pojo.request.queryDto.VehicleDictItemQueryDTO;
import com.tedu.vehicle.pojo.request.requestDto.VehicleDictItemRequestDTO;
import com.tedu.vehicle.pojo.vo.VehicleDictItemVO;
import com.tedu.vehicle.service.VehicleDictItemService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * 字典数据基本信息控制层
 */
@RestController
@RequestMapping("dictItem/basic/info")
@Api(tags = "字典数据信息模块")
public class VehicleDictItemController {

    @Resource
    private VehicleDictItemService vehicleDictItemService;

    @ApiOperation("字典数据基本信息分页查询")
    @ApiImplicitParams(
            value = {
                    @ApiImplicitParam(name = "dictQueryDTO", value = "DictQueryDTO",
                            required = false, dataType = "DictQueryDTO")
            })
    @GetMapping("/list/{dictId}/{page}/{pageSize}")
    public CommonResult list(@PathVariable("dictId") Integer dictId,
                             @PathVariable("page") Integer page,
                             @PathVariable("pageSize") Integer pageSize,
                             VehicleDictItemQueryDTO vehicleDictItemQueryDTO) {
        PaginationResult<VehicleDictItemVO> paginationResult = vehicleDictItemService.list(dictId, page, pageSize, vehicleDictItemQueryDTO);
        return CommonResult.success(paginationResult);
    }


    @ApiOperation("字典数据基本信息详情")
    @GetMapping("/detail/{id}")
    public CommonResult<VehicleDictItemVO> save(@PathVariable("id") Integer id) {
        return CommonResult.success(vehicleDictItemService.detail(id));
    }

    @ApiOperation("字典数据基本信息新增")
    @PostMapping("/save")
    public CommonResult save(@RequestBody VehicleDictItemRequestDTO vehicleDictItemRequestDTO) {
        vehicleDictItemService.save(vehicleDictItemRequestDTO);
        return CommonResult.success();
    }

    @ApiOperation("根据id删除")
    @DeleteMapping("/delete/{id}")
    public CommonResult delete(@PathVariable("id") Integer id) {
        vehicleDictItemService.delete(id);
        return CommonResult.success();
    }

    @ApiOperation("字典数据基本信息更新")
    @ApiImplicitParams(
            value = {
                    @ApiImplicitParam(name = "dictRequestDTO", value = "DictRequestDTO",
                            required = false, dataType = "DictRequestDTO")
            })
    @PutMapping("/update/{id}")
    public CommonResult update(@PathVariable("id") Integer id, @RequestBody VehicleDictItemRequestDTO vehicleDictItemRequestDTO) {
        vehicleDictItemService.update(id, vehicleDictItemRequestDTO);
        return CommonResult.success();
    }

    @ApiOperation("按照字典类型查询字典数据")
    @GetMapping("/getDictData/{dictType}")
    public CommonResult<List<VehicleDictItemVO>> getDictDataByDictType(@PathVariable("dictType") String dictType) {
        List<VehicleDictItemVO> list = vehicleDictItemService.getDictDataByDictType(dictType);
        return CommonResult.success(list);
    }
}
