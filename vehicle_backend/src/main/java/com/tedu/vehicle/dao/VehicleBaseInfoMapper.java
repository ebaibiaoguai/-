package com.tedu.vehicle.dao;

import com.tedu.vehicle.pojo.model.VehicleBaseInfo;
import com.tedu.vehicle.pojo.request.queryDto.VehicleBaseInfoQueryDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface VehicleBaseInfoMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(VehicleBaseInfo record);

    int insertSelective(VehicleBaseInfo record);

    VehicleBaseInfo selectByPrimaryKey(Integer id);

    List<VehicleBaseInfo> selectByPrimaryKeyUseGeo(List<String> ids);

    int updateByPrimaryKeySelective(VehicleBaseInfo record);

    int updateByPrimaryKey(VehicleBaseInfo record);

    int updateByCarId(VehicleBaseInfo record);

    void updateByCarIds(List<String> carIds);


    List<VehicleBaseInfo> selectByConditionForGeo(String  vehicleType);

    List<VehicleBaseInfo> selectByCondition(VehicleBaseInfoQueryDTO vehicleBaseInfoQueryDTO);
}