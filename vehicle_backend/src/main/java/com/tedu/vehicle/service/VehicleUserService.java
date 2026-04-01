package com.tedu.vehicle.service;

import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.pojo.request.queryDto.VehicleUserQueryDTO;
import com.tedu.vehicle.pojo.request.requestDto.VehicleUserRequestDTO;
import com.tedu.vehicle.pojo.vo.VehicleUserVO;

import java.util.List;


public interface VehicleUserService {
    void save(VehicleUserRequestDTO vehicleUserRequestDTO);

    VehicleUserVO detail(Integer id);

    void delete(Integer id);

    void update(Integer id, VehicleUserRequestDTO vehicleUserRequestDTO);

    PaginationResult<VehicleUserVO> list(Integer page, Integer pageSize, VehicleUserQueryDTO vehicleUserQueryDTO);

    void updateInStatus(List<Integer> idList);

    void updateStatus(List<Integer> idList);

    void resetPassword(List<Integer> idList);

    List<VehicleUserVO> selectByuserRole(VehicleUserQueryDTO vehicleUserQueryDTO);
}
