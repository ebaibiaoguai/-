package com.tedu.vehicle.service;

import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.pojo.request.queryDto.VehicleChargingContractQueryDTO;
import com.tedu.vehicle.pojo.vo.VehicleChargingContractVO;

public interface VehicleChargingContractService {
    PaginationResult<VehicleChargingContractVO> list(Integer page, Integer pageSize, VehicleChargingContractQueryDTO vehicleChargingContractQueryDTO);
}
