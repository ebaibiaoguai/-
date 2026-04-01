package com.tedu.vehicle.service;


import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.pojo.request.queryDto.VehicleRequestAuditQueryDTO;
import com.tedu.vehicle.pojo.request.requestDto.VehicleRequestAuditRequestDTO;
import com.tedu.vehicle.pojo.vo.VehicleRequestAuditVO;

import java.util.List;

public interface VehicleRequestAuditService {

    void save(VehicleRequestAuditRequestDTO vehicleRequestAuditRequestDTO);

    void update(Integer id, VehicleRequestAuditRequestDTO vehicleRequestAuditRequestDTO);

    VehicleRequestAuditVO detail(Integer id);

    void delete(Integer id);

    void revoke(List<Integer> idList);

    PaginationResult<VehicleRequestAuditVO> list(Integer page, Integer pageSize, VehicleRequestAuditQueryDTO vehicleRequestAuditQueryDTO);


}
