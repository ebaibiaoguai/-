package com.tedu.vehicle.dao;

import com.tedu.vehicle.pojo.model.VehicleInsurance;
import com.tedu.vehicle.pojo.request.queryDto.VehicleInsuranceQueryDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface VehicleInsuranceMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(VehicleInsurance record);

    int insertSelective(VehicleInsurance record);

    VehicleInsurance selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(VehicleInsurance record);

    int updateByPrimaryKey(VehicleInsurance record);

    List<VehicleInsurance> selectByCondition(VehicleInsuranceQueryDTO vehicleInsuranceQueryDTO);
}