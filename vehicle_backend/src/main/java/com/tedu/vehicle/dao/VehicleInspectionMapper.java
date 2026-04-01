package com.tedu.vehicle.dao;

import com.tedu.vehicle.pojo.model.VehicleInspection;
import com.tedu.vehicle.pojo.request.queryDto.VehicleInspectionQueryDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface VehicleInspectionMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(VehicleInspection record);

    int insertSelective(VehicleInspection record);

    VehicleInspection selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(VehicleInspection record);

    int updateByPrimaryKey(VehicleInspection record);

    List<VehicleInspection> selectByCondition(VehicleInspectionQueryDTO vehicleInspectionQueryDTO);
}