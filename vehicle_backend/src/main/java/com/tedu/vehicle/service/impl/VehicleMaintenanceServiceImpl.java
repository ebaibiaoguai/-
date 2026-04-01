package com.tedu.vehicle.service.impl;

import com.github.pagehelper.PageInfo;
import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.constant.Constance;
import com.tedu.vehicle.dao.VehicleUserMapper;
import com.tedu.vehicle.dao.VehicleMaintenanceMapper;
import com.tedu.vehicle.dao.VehicleBaseInfoMapper;
import com.tedu.vehicle.pojo.model.VehicleUser;
import com.tedu.vehicle.pojo.model.VehicleBaseInfo;
import com.tedu.vehicle.pojo.model.VehicleMaintenance;
import com.tedu.vehicle.pojo.request.baseRequest.PageRequestDTO;
import com.tedu.vehicle.pojo.request.queryDto.VehicleMaintenanceQueryDTO;
import com.tedu.vehicle.pojo.request.requestDto.VehicleMaintenanceRequestDTO;
import com.tedu.vehicle.pojo.vo.VehicleMaintenanceVO;
import com.tedu.vehicle.service.VehicleMaintenanceService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class VehicleMaintenanceServiceImpl implements VehicleMaintenanceService {

    @Resource
    VehicleMaintenanceMapper vehicleMaintenanceMapper;

    @Resource
    VehicleBaseInfoMapper vehicleBaseInfoMapper;

    @Resource
    VehicleUserMapper vehicleUserMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void save(VehicleMaintenanceRequestDTO vehicleMaintenanceRequestDTO) {
        VehicleMaintenance vehicleMaintenance = new VehicleMaintenance();
        BeanUtils.copyProperties(vehicleMaintenanceRequestDTO, vehicleMaintenance);
        Date date = new Date();
        //设置创建时间以及更新时间
        vehicleMaintenance.setCreateTime(date);
        vehicleMaintenance.setUpdateTime(date);
        vehicleMaintenanceMapper.insert(vehicleMaintenance);

    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Integer id) {

        vehicleMaintenanceMapper.deleteByPrimaryKey(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(Integer id, VehicleMaintenanceRequestDTO vehicleMaintenanceRequestDTO) {
        VehicleMaintenance vehicleMaintenance = new VehicleMaintenance();
        BeanUtils.copyProperties(vehicleMaintenanceRequestDTO, vehicleMaintenance);
        vehicleMaintenance.setId(id);
        vehicleMaintenance.setUpdateTime(new Date());
        vehicleMaintenanceMapper.updateByPrimaryKeySelective(vehicleMaintenance);
    }


    @Override
    public VehicleMaintenanceVO detail(Integer id) {
        VehicleMaintenance vehicleMaintenance = vehicleMaintenanceMapper.selectByPrimaryKey(id);
        if (null == vehicleMaintenance) {
            return null;
        }
        VehicleMaintenanceVO vehicleMaintenanceVO = new VehicleMaintenanceVO();
        BeanUtils.copyProperties(vehicleMaintenance, vehicleMaintenanceVO);

        Integer senderId = vehicleMaintenanceVO.getSender();
        VehicleUser vehicleUser = vehicleUserMapper.selectByPrimaryKey(senderId);
        vehicleMaintenanceVO.setSenderName(vehicleUser == null ? Constance.EMPTY_STR : vehicleUser.getUsername());
        return vehicleMaintenanceVO;
    }

    @Override
    public PaginationResult<VehicleMaintenanceVO> list(Integer page, Integer pageSize, VehicleMaintenanceQueryDTO vehicleMaintenanceQueryDTO) {
        //加入分页
        new PageRequestDTO(page, pageSize);
        List<VehicleMaintenance> list = vehicleMaintenanceMapper.selectByCondition(vehicleMaintenanceQueryDTO);
        PageInfo<VehicleMaintenance> pageInfo = new PageInfo<>(list);

        List<VehicleMaintenanceVO> vehicleMaintenanceList = pageInfo.getList().stream().map(vehicleMaintenance -> {
            VehicleMaintenanceVO vehicleMaintenanceVO = new VehicleMaintenanceVO();
            BeanUtils.copyProperties(vehicleMaintenance, vehicleMaintenanceVO);
            VehicleBaseInfo vehicle = vehicleBaseInfoMapper.selectByPrimaryKey(vehicleMaintenanceVO.getVehicleId());
            vehicleMaintenanceVO.setBrand(vehicle == null ? Constance.EMPTY_STR : vehicle.getBrand());

            Integer senderId = vehicleMaintenance.getSender();
            VehicleUser vehicleUser = vehicleUserMapper.selectByPrimaryKey(senderId);
            vehicleMaintenanceVO.setSenderName(vehicleUser == null ? Constance.EMPTY_STR : vehicleUser.getUsername());

            return vehicleMaintenanceVO;
        }).collect(Collectors.toList());

        return new PaginationResult<>(pageInfo.getTotal(), vehicleMaintenanceList);

    }
}
