package com.tedu.vehicle.dao;

import com.tedu.vehicle.pojo.model.VehicleDictItem;
import com.tedu.vehicle.pojo.request.queryDto.VehicleDictItemQueryDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface VehicleDictItemMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(VehicleDictItem record);

    int insertSelective(VehicleDictItem record);

    VehicleDictItem selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(VehicleDictItem record);

    int updateByPrimaryKey(VehicleDictItem record);

    List<VehicleDictItem> selectByCondition(VehicleDictItemQueryDTO vehicleDictItemQueryDTO);
}