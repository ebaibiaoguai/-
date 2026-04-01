package com.tedu.vehicle.dao;

import com.tedu.vehicle.pojo.model.VehicleRegistration;
import com.tedu.vehicle.pojo.request.queryDto.VehicleRegistrationQueryDTO;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VehicleRegistrationMapper {

    int deleteByPrimaryKey(Integer id);

    int insert(VehicleRegistration record);

    int insertSelective(VehicleRegistration record);

    VehicleRegistration selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(VehicleRegistration record);

    int updateByPrimaryKey(VehicleRegistration record);

    List<VehicleRegistration> selectByCondition(VehicleRegistrationQueryDTO vehicleRegistrationQueryDTO);

}