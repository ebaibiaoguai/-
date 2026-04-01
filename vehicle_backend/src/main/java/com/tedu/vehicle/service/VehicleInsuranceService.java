package com.tedu.vehicle.service;

import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.pojo.request.queryDto.VehicleInsuranceQueryDTO;
import com.tedu.vehicle.pojo.request.requestDto.VehicleInsuranceRequestDTO;
import com.tedu.vehicle.pojo.vo.VehicleInsuranceVO;

public interface VehicleInsuranceService {

    void save(VehicleInsuranceRequestDTO vehicleInsuranceRequestDTO);

    VehicleInsuranceVO detail(Integer id);

    void delete(Integer id);

    void update(Integer id, VehicleInsuranceRequestDTO vehicleInsuranceRequestDTO);


    PaginationResult<VehicleInsuranceVO> list(Integer page, Integer pageSize, VehicleInsuranceQueryDTO vehicleInsuranceQueryDTO);
}
