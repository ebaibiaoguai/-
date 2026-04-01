package com.tedu.vehicle.service.impl;

import com.github.pagehelper.PageInfo;
import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.constant.Constance;
import com.tedu.vehicle.dao.VehicleUserMapper;
import com.tedu.vehicle.dao.VehicleInspectionMapper;
import com.tedu.vehicle.dao.VehicleBaseInfoMapper;
import com.tedu.vehicle.enums.InspectionStatusEnum;
import com.tedu.vehicle.pojo.model.VehicleUser;
import com.tedu.vehicle.pojo.model.VehicleBaseInfo;
import com.tedu.vehicle.pojo.model.VehicleInspection;
import com.tedu.vehicle.pojo.request.baseRequest.PageRequestDTO;
import com.tedu.vehicle.pojo.request.queryDto.VehicleInspectionQueryDTO;
import com.tedu.vehicle.pojo.request.requestDto.VehicleInspectionRequestDTO;
import com.tedu.vehicle.pojo.vo.VehicleInspectionVO;
import com.tedu.vehicle.service.VehicleInspectionService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class VehicleInspectionServiceImpl implements VehicleInspectionService {

    @Resource
    VehicleInspectionMapper vehicleInspectionMapper;

    @Resource
    VehicleBaseInfoMapper vehicleBaseInfoMapper;

    @Resource
    VehicleUserMapper vehicleUserMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void save(VehicleInspectionRequestDTO vehicleInspectionRequestDTO) {
        VehicleInspection vehicleInspection = new VehicleInspection();
        BeanUtils.copyProperties(vehicleInspectionRequestDTO, vehicleInspection);
        Date date = new Date();
        //设置创建时间以及更新时间
        vehicleInspection.setCreateTime(date);
        vehicleInspection.setUpdateTime(date);
        vehicleInspectionMapper.insert(vehicleInspection);

    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Integer id) {
        vehicleInspectionMapper.deleteByPrimaryKey(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(Integer id, VehicleInspectionRequestDTO vehicleInspectionRequestDTO) {
        VehicleInspection vehicleInspection = new VehicleInspection();
        BeanUtils.copyProperties(vehicleInspectionRequestDTO, vehicleInspection);
        vehicleInspection.setId(id);
        vehicleInspection.setUpdateTime(new Date());
        vehicleInspectionMapper.updateByPrimaryKeySelective(vehicleInspection);

    }


    @Override
    public VehicleInspectionVO detail(Integer id) {
        VehicleInspection vehicleInspection = vehicleInspectionMapper.selectByPrimaryKey(id);
        if (null == vehicleInspection) {
            return null;
        }
        VehicleInspectionVO vehicleInspectionVO = new VehicleInspectionVO();
        BeanUtils.copyProperties(vehicleInspection, vehicleInspectionVO);

        //查询车辆详情，拿到品牌名
        Integer vehicleId = vehicleInspectionVO.getVehicleId();
        VehicleBaseInfo vehicle = vehicleBaseInfoMapper.selectByPrimaryKey(vehicleId);
        if (vehicle != null) {
            String brand = vehicle.getBrand();
            vehicleInspectionVO.setBrand(brand);
        }
        Integer senderId = vehicleInspection.getSender();
        VehicleUser vehicleUser = vehicleUserMapper.selectByPrimaryKey(senderId);
        vehicleInspectionVO.setSenderName(vehicleUser == null ? Constance.EMPTY_STR : vehicleUser.getUsername());
        return vehicleInspectionVO;
    }

    @Override
    public PaginationResult<VehicleInspectionVO> list(Integer page, Integer pageSize, VehicleInspectionQueryDTO vehicleInspectionQueryDTO) {
        //加入分页
        new PageRequestDTO(page, pageSize);

        List<Integer> statusList = new ArrayList<>();
        if (null == vehicleInspectionQueryDTO.getStatus()) {
            statusList.add(InspectionStatusEnum.PASS.getCode());
            statusList.add(InspectionStatusEnum.FAILED.getCode());
        } else {
            statusList.add(vehicleInspectionQueryDTO.getStatus());
        }
        vehicleInspectionQueryDTO.setStatusList(statusList);

        List<VehicleInspection> vehicleInspectionList = vehicleInspectionMapper.selectByCondition(vehicleInspectionQueryDTO);

        PageInfo<VehicleInspection> pageInfo = new PageInfo<>(vehicleInspectionList);

        List<VehicleInspectionVO> vehicleInspectionVOList = pageInfo.getList().stream().map(vehicleInspection -> {
            VehicleInspectionVO vehicleInspectionVO = new VehicleInspectionVO();
            BeanUtils.copyProperties(vehicleInspection, vehicleInspectionVO);
            VehicleBaseInfo vehicle = vehicleBaseInfoMapper.selectByPrimaryKey(vehicleInspectionVO.getVehicleId());
            vehicleInspectionVO.setBrand(vehicle == null ? Constance.EMPTY_STR : vehicle.getBrand());

            Integer senderId = vehicleInspection.getSender();
            VehicleUser vehicleUser = vehicleUserMapper.selectByPrimaryKey(senderId);
            vehicleInspectionVO.setSenderName(vehicleUser == null ? Constance.EMPTY_STR : vehicleUser.getUsername());
            return vehicleInspectionVO;
        }).collect(Collectors.toList());

        return new PaginationResult<>(pageInfo.getTotal(), vehicleInspectionVOList);

    }
}
