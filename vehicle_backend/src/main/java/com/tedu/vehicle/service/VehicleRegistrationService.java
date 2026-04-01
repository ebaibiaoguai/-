package com.tedu.vehicle.service;

import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.pojo.request.queryDto.VehicleRegistrationQueryDTO;
import com.tedu.vehicle.pojo.request.requestDto.VehicleRegistrationRequestDTO;
import com.tedu.vehicle.pojo.vo.VehicleRegistrationVO;


public interface VehicleRegistrationService {

    void save(VehicleRegistrationRequestDTO vehicleRegistrationRequestDTO);

    void delete(Integer id);

    void update(Integer id, VehicleRegistrationRequestDTO vehicleRegistrationRequestDTO);

    VehicleRegistrationVO detail(Integer id);

    PaginationResult<VehicleRegistrationVO> list(Integer page, Integer pageSize, VehicleRegistrationQueryDTO vehicleRegistrationQueryDTO);

}
