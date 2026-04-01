package com.tedu.vehicle.dao;

import com.tedu.vehicle.pojo.model.VehicleOrder;
import com.tedu.vehicle.pojo.request.queryDto.VehicleOrderQueryDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface VehicleOrderMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(VehicleOrder record);

    int insertSelective(VehicleOrder record);

    VehicleOrder selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(VehicleOrder record);

    int updateByPrimaryKey(VehicleOrder record);

    void batchInsert(List<VehicleOrder> list);

    List<VehicleOrder> selectByCondition(VehicleOrderQueryDTO vehicleOrderQueryDTO);
}