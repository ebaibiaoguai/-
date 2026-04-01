package com.tedu.vehicle.dao;

import com.tedu.vehicle.pojo.model.VehicleMaintenance;
import com.tedu.vehicle.pojo.request.queryDto.VehicleMaintenanceQueryDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface VehicleMaintenanceMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(VehicleMaintenance record);

    int insertSelective(VehicleMaintenance record);

    VehicleMaintenance selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(VehicleMaintenance record);

    int updateByPrimaryKey(VehicleMaintenance record);

    List<VehicleMaintenance> selectByCondition(VehicleMaintenanceQueryDTO vehicleMaintenanceQueryDTO);
}