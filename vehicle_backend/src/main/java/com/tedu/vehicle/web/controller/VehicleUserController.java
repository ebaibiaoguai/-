package com.tedu.vehicle.web.controller;

import com.tedu.vehicle.common.CommonResult;
import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.pojo.request.queryDto.VehicleUserQueryDTO;
import com.tedu.vehicle.pojo.request.requestDto.VehicleUserRequestDTO;
import com.tedu.vehicle.pojo.vo.VehicleUserVO;
import com.tedu.vehicle.service.VehicleUserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.util.List;

/**
 * 用户基本信息控制层
 */
@RestController
@RequestMapping("user/basic/info")
@Api(tags = "用户基本信息模块")
public class VehicleUserController {

    @Resource
    private VehicleUserService vehicleUserService;

    @ApiOperation("密码重置")
    @PostMapping("/resetPassword")
    public CommonResult<Void> resetPassword(@RequestBody List<Integer> idList) {
        vehicleUserService.resetPassword(idList);
        return CommonResult.success();
    }


    @ApiOperation("修改用户状态为禁用")
    @PostMapping("/updateInStatus")
    public CommonResult<Void> updateInStatus(@RequestBody List<Integer> idList) {
        vehicleUserService.updateInStatus(idList);
        return CommonResult.success();
    }

    @ApiOperation("修改用户状态为启动")
    @PostMapping("/updateStatus")
    public CommonResult<Void> updateStatus(@RequestBody List<Integer> idList) {
        vehicleUserService.updateStatus(idList);
        return CommonResult.success();
    }

    @ApiOperation("用户基本信息分页查询")
    @ApiImplicitParams(
            value = {
                    @ApiImplicitParam(name = "userQueryDTO", value = "UserQueryDTO",
                            required = false, dataType = "UserQueryDTO")
            })
    @GetMapping("/list/{page}/{pageSize}")
    public CommonResult<PaginationResult<VehicleUserVO>> list(@PathVariable("page") Integer page,
                                                              @PathVariable("pageSize") Integer pageSize,
                                                              VehicleUserQueryDTO vehicleUserQueryDTO) {
        PaginationResult<VehicleUserVO> paginationResult = vehicleUserService.list(page, pageSize, vehicleUserQueryDTO);
        return CommonResult.success(paginationResult);
    }

    @ApiOperation("查询全部用户信息")
    @ApiImplicitParams(
            value = {
                    @ApiImplicitParam(name = "userQueryDTO", value = "UserQueryDTO",
                            required = false, dataType = "UserQueryDTO")
            })
    @GetMapping("/list")
    public CommonResult<List> list(VehicleUserQueryDTO vehicleUserQueryDTO) {
        List<VehicleUserVO> ResultList = vehicleUserService.selectByuserRole(vehicleUserQueryDTO);
        return CommonResult.success(ResultList);
    }

    @ApiOperation("用户基本信息更新")
    @ApiImplicitParams(
            value = {
                    @ApiImplicitParam(name = "userRequestDTO", value = "UserRequestDTO",
                            required = false, dataType = "UserRequestDTO")
            })
    @PutMapping("/update/{id}")
    public CommonResult<Void> update(@PathVariable("id") Integer id, @RequestBody VehicleUserRequestDTO vehicleUserRequestDTO) {
        vehicleUserService.update(id, vehicleUserRequestDTO);
        return CommonResult.success();
    }


    @ApiOperation("根据id删除")
    @DeleteMapping("/delete/{id}")
    public CommonResult<Void> delete(@PathVariable("id") Integer id) {
        vehicleUserService.delete(id);
        return CommonResult.success();
    }

    @ApiOperation("用户基本信息详情")
    @GetMapping("/detail/{id}")
    public CommonResult<VehicleUserVO> save(@PathVariable("id") Integer id) {
        return CommonResult.success(vehicleUserService.detail(id));
    }

    @PostMapping("/loginout")
    @ApiOperation("用户登出")
    public CommonResult<Void> loginout(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null) {
            new SecurityContextLogoutHandler().logout(req, resp, auth);
        }
        return CommonResult.success();
    }


    @PostMapping("/save")
    @ApiOperation("新增用户")
    @ApiImplicitParams(
            value = {
                    @ApiImplicitParam(name = "userRequestDTO", value = "UserRequestDTO",
                            required = false, dataType = "UserRequestDTO")
            })
    public CommonResult<Void> save(@RequestBody @Valid VehicleUserRequestDTO vehicleUserRequestDTO) {
        vehicleUserService.save(vehicleUserRequestDTO);
        return CommonResult.success();
    }

}
