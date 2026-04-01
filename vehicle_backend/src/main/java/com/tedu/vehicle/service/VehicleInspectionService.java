package com.tedu.vehicle.service;

import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.pojo.request.queryDto.VehicleInspectionQueryDTO;
import com.tedu.vehicle.pojo.request.requestDto.VehicleInspectionRequestDTO;
import com.tedu.vehicle.pojo.vo.VehicleInspectionVO;

public interface VehicleInspectionService {

    void save(VehicleInspectionRequestDTO vehicleInspectionRequestDTO);

    void delete(Integer id);

    void update(Integer id, VehicleInspectionRequestDTO vehicleInspectionRequestDTO);

    VehicleInspectionVO detail(Integer id);

    PaginationResult<VehicleInspectionVO> list(Integer page, Integer pageSize, VehicleInspectionQueryDTO vehicleInspectionQueryDTO);
}
