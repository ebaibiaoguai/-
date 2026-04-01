package com.tedu.vehicle.service;

import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.pojo.request.queryDto.VehicleOrderQueryDTO;
import com.tedu.vehicle.pojo.vo.VehicleOrderVO;

public interface VehicleOrderService {

    PaginationResult<VehicleOrderVO> list(Integer page, Integer pageSize, VehicleOrderQueryDTO vehicleOrderQueryDTO);

}
