package com.tedu.vehicle.service;

import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.pojo.request.queryDto.VehicleBaseInfoQueryDTO;
import com.tedu.vehicle.pojo.request.requestDto.VehicleBaseInfoRequestDTO;
import com.tedu.vehicle.pojo.vo.VehicleVO;

import java.util.List;

public interface VehicleBaseInfoService {

    void save(VehicleBaseInfoRequestDTO vehicleBaseInfoRequestDTO);

    void delete(Integer id);

    void update(Integer id, VehicleBaseInfoRequestDTO vehicleBaseInfoRequestDTO);

    void returnCar(List<Integer> idList);

    VehicleVO detail(Integer id);

    PaginationResult<VehicleVO> list(Integer page, Integer pageSize, VehicleBaseInfoQueryDTO vehicleBaseInfoQueryDTO);

    PaginationResult<VehicleVO> geoList(Integer page, Integer pageSize, String vehicleType);

}
