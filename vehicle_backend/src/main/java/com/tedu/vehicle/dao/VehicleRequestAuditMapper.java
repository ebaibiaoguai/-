package com.tedu.vehicle.dao;

import com.tedu.vehicle.pojo.model.VehicleApprovalRelaAudit;
import com.tedu.vehicle.pojo.model.VehicleRequestAudit;
import com.tedu.vehicle.pojo.request.queryDto.VehicleAllocationQueryDTO;
import com.tedu.vehicle.pojo.request.queryDto.VehicleRequestAuditQueryDTO;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface VehicleRequestAuditMapper {

    int deleteByPrimaryKey(Integer id);

    int insert(VehicleRequestAudit record);

    int insertSelective(VehicleRequestAudit record);

    VehicleRequestAudit selectByPrimaryKey(Integer id);

    List<VehicleRequestAudit> selectByPrimaryKeyAndStatus(List<Integer> requestId, Integer auditStatus);

    int updateByPrimaryKeySelective(VehicleRequestAudit record);

    int updateByPrimaryKey(VehicleRequestAudit record);

    int revoke(Integer auditStatus);

    List<VehicleRequestAudit> selectByCondition(VehicleRequestAuditQueryDTO vehicleRequestAuditQueryDTO);

    List<VehicleRequestAudit> selectByAuditStatusVId(VehicleAllocationQueryDTO vehicleAllocationQueryDTO);

    List<VehicleApprovalRelaAudit> selectByRequestId(Integer id);
}