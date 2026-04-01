package com.tedu.vehicle.service;

import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.pojo.request.queryDto.VehicleDictQueryDTO;
import com.tedu.vehicle.pojo.request.requestDto.VehicleDictRequestDTO;
import com.tedu.vehicle.pojo.vo.VehicleDictVO;

public interface VehicleDictService {

    void save(VehicleDictRequestDTO vehicleDictRequestDTO);

    void delete(Integer id);

    void update(Integer id, VehicleDictRequestDTO vehicleDictRequestDTO);

    VehicleDictVO detail(Integer id);

    PaginationResult<VehicleDictVO> list(Integer page, Integer pageSize, VehicleDictQueryDTO vehicleDictQueryDTO);
}
