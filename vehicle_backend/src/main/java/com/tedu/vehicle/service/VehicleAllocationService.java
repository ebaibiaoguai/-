package com.tedu.vehicle.service;

import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.pojo.request.queryDto.VehicleAllocationQueryDTO;
import com.tedu.vehicle.pojo.vo.VehicleAllocationVO;

public interface VehicleAllocationService {

    PaginationResult<VehicleAllocationVO> list(Integer page, Integer pageSize, VehicleAllocationQueryDTO vehicleAllocationQueryDTO);

    VehicleAllocationVO detail(Integer id);

    void update(Integer id, Integer vehicleId);
}
