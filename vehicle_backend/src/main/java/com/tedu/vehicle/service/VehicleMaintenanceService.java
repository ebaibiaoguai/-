package com.tedu.vehicle.service;

import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.pojo.request.queryDto.VehicleMaintenanceQueryDTO;
import com.tedu.vehicle.pojo.request.requestDto.VehicleMaintenanceRequestDTO;
import com.tedu.vehicle.pojo.vo.VehicleMaintenanceVO;

public interface VehicleMaintenanceService {

    void save(VehicleMaintenanceRequestDTO vehicleMaintenanceRequestDTO);

    void delete(Integer id);

    void update(Integer id, VehicleMaintenanceRequestDTO vehicleMaintenanceRequestDTO);

    VehicleMaintenanceVO detail(Integer id);

    PaginationResult<VehicleMaintenanceVO> list(Integer page, Integer pageSize, VehicleMaintenanceQueryDTO vehicleMaintenanceQueryDTO);
}
