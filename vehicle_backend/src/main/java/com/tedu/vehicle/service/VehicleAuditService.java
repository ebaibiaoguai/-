package com.tedu.vehicle.service;

import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.pojo.request.requestDto.VehicleAuditRequestDTO;
import com.tedu.vehicle.pojo.vo.VehicleRequestAuditVO;

public interface VehicleAuditService {

    PaginationResult<VehicleRequestAuditVO> list(Integer page, Integer pageSize, Integer auditStatus);

    void update(VehicleAuditRequestDTO vehicleAuditRequestDTO);
}
