package com.tedu.vehicle.dao;

import com.tedu.vehicle.pojo.model.VehicleApprovalRela;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VehicleApprovalRelaMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(VehicleApprovalRela record);

    int insertSelective(VehicleApprovalRela record);

    VehicleApprovalRela selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(VehicleApprovalRela record);

    int updateByPrimaryKey(VehicleApprovalRela record);

    int deleteByRequestId(Integer id);

    List<VehicleApprovalRela> selectByuserIdAndAuditStatus(Integer userId, Integer auditStatus);

    VehicleApprovalRela selectByRequertIdAndUserId(Integer requestId, Integer userId);

    VehicleApprovalRela selectByRequertIdAndSort(Integer requestId, Integer sort);

    List<VehicleApprovalRela> selectByUserApprovalId(Integer id);
}