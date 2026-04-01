package com.tedu.vehicle.dao;

import com.tedu.vehicle.pojo.model.VehicleChargingContract;
import com.tedu.vehicle.pojo.request.queryDto.VehicleChargingContractQueryDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface VehicleChargingContractMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(VehicleChargingContract record);

    int insertSelective(VehicleChargingContract record);

    VehicleChargingContract selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(VehicleChargingContract record);

    int updateByPrimaryKey(VehicleChargingContract record);

    void batchInsert(List<VehicleChargingContract> vehicleChargingContractList);

    List<VehicleChargingContract> selectByCondition(VehicleChargingContractQueryDTO vehicleChargingContractQueryDTO);

}