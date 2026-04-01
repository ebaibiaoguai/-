package com.tedu.vehicle.dao;


import com.tedu.vehicle.pojo.model.VehicleUser;
import com.tedu.vehicle.pojo.request.queryDto.VehicleUserQueryDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface VehicleUserMapper {

    int deleteByPrimaryKey(Integer id);

    int insert(VehicleUser record);

    int insertSelective(VehicleUser record);

    VehicleUser selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(VehicleUser record);

    int updateByPrimaryKey(VehicleUser record);

    VehicleUser findUserByPhone(String phone);

    List<VehicleUser> selectByCondition(VehicleUserQueryDTO vehicleUserQueryDTO);

    List<Integer> selectByUsername(String username);

    List<VehicleUser> getUserById(Byte userRole);

    List<VehicleUser> getAllUsers();
}
