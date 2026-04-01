package com.tedu.vehicle.dao;

import com.tedu.vehicle.pojo.model.VehicleDict;
import com.tedu.vehicle.pojo.request.queryDto.VehicleDictQueryDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface VehicleDictMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(VehicleDict record);

    int insertSelective(VehicleDict record);

    VehicleDict selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(VehicleDict record);

    int updateByPrimaryKey(VehicleDict record);

    List<VehicleDict> selectByCondition(VehicleDictQueryDTO vehicleDictQueryDTO);
}