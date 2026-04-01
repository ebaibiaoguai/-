package com.tedu.vehicle.web.controller;

import cn.hutool.json.JSONObject;
import com.tedu.vehicle.common.CommonResult;
import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.pojo.model.GeoFenceCar;
import com.tedu.vehicle.pojo.request.queryDto.GeoFenceCarQueryDto;
import com.tedu.vehicle.pojo.request.queryDto.GeoFenceQueryDto;
import com.tedu.vehicle.pojo.request.requestDto.GeoCarInfoDTO;
import com.tedu.vehicle.pojo.request.requestDto.GeoInsetDTO;
import com.tedu.vehicle.pojo.vo.AllocationGeoVo;
import com.tedu.vehicle.pojo.vo.GeoFenceVO;
import com.tedu.vehicle.service.GeoFenceService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/geofence")
@Api(tags = "地理围栏")
public class GeoFenceController {

    @Resource
    private GeoFenceService geoFenceService;


    @ApiOperation("围栏信息分页查询")
    @ApiImplicitParams(
            value = {
                    @ApiImplicitParam(name = "geoFenceQueryDto", value = "GeoFenceQueryDto",
                            required = false, dataType = "GeoFenceQueryDto")
            })
    @GetMapping("/list/{page}/{pageSize}")
    public CommonResult list(@PathVariable("page") Integer page,
                             @PathVariable("pageSize") Integer pageSize,
                             GeoFenceQueryDto geoFenceQueryDto) {
        PaginationResult<GeoFenceVO> paginationResult = geoFenceService.list(page, pageSize, geoFenceQueryDto);
        return CommonResult.success(paginationResult);
    }


    @ApiOperation("围栏车辆信息查询")
    @GetMapping("/allocationGeoQuery/{page}/{pageSize}")
    public CommonResult allocationGeoQuery(@PathVariable("page") Integer page,
                                           @PathVariable("pageSize") Integer pageSize,
                                           GeoFenceQueryDto geoFenceQueryDto)  {
        PaginationResult<AllocationGeoVo> paginationResult =geoFenceService.allocationGeoQuery(page,pageSize,geoFenceQueryDto);
        return CommonResult.success(paginationResult);
    }


    @ApiOperation("分配用车查询")
    @GetMapping("/geoCarQuery/{page}/{pageSize}")
    public CommonResult geoCarQuery(@PathVariable("page") Integer page,
                                    @PathVariable("pageSize") Integer pageSize, GeoFenceCarQueryDto geoFenceCarQueryDto) {
        PaginationResult<GeoFenceCar> paginationResult= geoFenceService.geoCarQuery(page,pageSize,geoFenceCarQueryDto);
        return CommonResult.success(paginationResult);
    }



    @ApiOperation("新增围栏")
    @PostMapping("/insert")
    public CommonResult insert(@RequestBody GeoInsetDTO geoInsetDTO) throws Exception {
        geoFenceService.insert(geoInsetDTO);
        return CommonResult.success();
    }

    @ApiOperation("新增围栏车辆")
    @PostMapping("/insertCar")
    public CommonResult insertCar(@RequestBody GeoCarInfoDTO geoCarInfoDTO) throws Exception {
        geoFenceService.insertCar(geoCarInfoDTO);
        return CommonResult.success();
    }

    @ApiOperation("编辑信息")
    @PutMapping("/update")
    public CommonResult update(@RequestBody GeoInsetDTO geoInsetDTO) throws Exception {
        geoFenceService.update(geoInsetDTO);
        return CommonResult.success();
    }

    @ApiOperation("编辑围栏状态")
    @PutMapping("/updateGeoStats/{id}/{geoFenceState}")
    public CommonResult updateGeoStats(@PathVariable("id") String id,@PathVariable("geoFenceState") String geoFenceState) throws Exception {
        geoFenceService.updateGeoStats(id,geoFenceState);
        return CommonResult.success();
    }

    @ApiOperation("根据id删除围栏")
    @DeleteMapping("/delete/{id}")
    public CommonResult delete(@PathVariable("id") String id) throws Exception {
        geoFenceService.delete(id);
        return CommonResult.success();
    }
    @ApiOperation("车辆终端百度服务查询")
    @GetMapping("/queryEagleEye/{entity}")
    public CommonResult queryEagleEye(@PathVariable("entity") String entity) throws Exception {
        // geoFenceService.delete(id);
        //  ModelAndView modelAndView = new ModelAndView("redirect:映射路径https://lbsyun.baidu.com/trace/admin/service");
        Object json =geoFenceService.queryEntityByEagleEye(entity);
        return CommonResult.success(json);
    }



    @ApiOperation("根据licenseid删除车辆")
    @DeleteMapping("/deleteVehicle/{licenseid}")
    public CommonResult deleteVehicle(@PathVariable("licenseid") String licenseid) {
        geoFenceService.deleteVehicle(licenseid);
        return CommonResult.success();
    }

}
