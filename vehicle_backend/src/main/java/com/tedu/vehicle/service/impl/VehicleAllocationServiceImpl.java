package com.tedu.vehicle.service.impl;


import com.github.pagehelper.PageInfo;
import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.constant.Constance;
import com.tedu.vehicle.dao.*;
import com.tedu.vehicle.enums.AuditStatusEnum;
import com.tedu.vehicle.enums.VehicleStatusEnum;
import com.tedu.vehicle.pojo.model.GeoFence;
import com.tedu.vehicle.pojo.model.VehicleBaseInfo;
import com.tedu.vehicle.pojo.model.VehicleRequestAudit;
import com.tedu.vehicle.pojo.model.VehicleUser;
import com.tedu.vehicle.pojo.request.baseRequest.PageRequestDTO;
import com.tedu.vehicle.pojo.request.queryDto.VehicleAllocationQueryDTO;
import com.tedu.vehicle.pojo.vo.VehicleAllocationVO;
import com.tedu.vehicle.service.VehicleAllocationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class VehicleAllocationServiceImpl implements VehicleAllocationService {

    @Resource
    VehicleRequestAuditMapper vehicleRequestAuditMapper;

    @Resource
    private VehicleBaseInfoMapper vehicleBaseInfoMapper;

    @Resource
    private VehicleUserMapper vehicleUserMapper;


    @Resource
    private GeoFenceCarMapper geoFenceCarMapper;

    @Resource
    private GeoFenceMapper geoFenceMapper;


    @Override
    @Transactional(rollbackFor = Exception.class)
    public PaginationResult<VehicleAllocationVO> list(Integer page, Integer pageSize, VehicleAllocationQueryDTO vehicleAllocationQueryDTO) {

        //加入分页
        if (vehicleAllocationQueryDTO.getUsername() != null) {
            List<Integer> userIds = vehicleUserMapper.selectByUsername(vehicleAllocationQueryDTO.getUsername());
            if (userIds.size() < 1 && vehicleAllocationQueryDTO.getUsername() != null) {
                userIds.add(0);
            }
            vehicleAllocationQueryDTO.setIdList(userIds);
        }

        new PageRequestDTO(page, pageSize);
        List<VehicleRequestAudit> list = vehicleRequestAuditMapper.selectByAuditStatusVId(vehicleAllocationQueryDTO);

        PageInfo<VehicleRequestAudit> pageInfo = new PageInfo<>(list);
        List<VehicleAllocationVO> AllocationVOList = pageInfo.getList().stream().map(vehicleRequestAudit -> {
            VehicleAllocationVO vehicleAllocationVO = new VehicleAllocationVO();
            BeanUtils.copyProperties(vehicleRequestAudit, vehicleAllocationVO);
            VehicleUser vehicleUser = vehicleUserMapper.selectByPrimaryKey(vehicleRequestAudit.getUserId());
            vehicleAllocationVO.setUsername(vehicleUser == null ? Constance.EMPTY_STR : vehicleUser.getUsername());
            if (4 == vehicleAllocationQueryDTO.getAuditStatus()) {
                VehicleBaseInfo vehicle = vehicleBaseInfoMapper.selectByPrimaryKey(vehicleRequestAudit.getVehicleId());
                GeoFence geoFence = new GeoFence();
                if (vehicle == null) {
                    geoFence = null;
                } else {
                    vehicleAllocationVO.setLicense(vehicle.getLicense());
                    vehicleAllocationVO.setModel(vehicle.getModel());
                    // 根据车辆找到对应的电子围栏 fence_id
                    String geoId = geoFenceCarMapper.selectByLicenseid(vehicle.getId().toString());
                    geoFence = geoFenceMapper.selectBygeoFenceid(geoId);
                }
                vehicleAllocationVO.setGeoFenceName(geoFence == null ? Constance.EMPTY_STR : geoFence.getGeoFenceName());
            }
            return vehicleAllocationVO;
        }).collect(Collectors.toList());

        return new PaginationResult<>(pageInfo.getTotal(), AllocationVOList);
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(Integer id, Integer vehicleId) {
        VehicleRequestAudit vehicleRequestAudit = new VehicleRequestAudit();
        vehicleRequestAudit.setId(id);
        vehicleRequestAudit.setVehicleId(vehicleId);
        vehicleRequestAudit.setAuditStatus(AuditStatusEnum.ASSIGNED.getCode());
        vehicleRequestAuditMapper.updateByPrimaryKeySelective(vehicleRequestAudit);
        //设置车辆的状态为占用
        VehicleBaseInfo vehicle = new VehicleBaseInfo();
        vehicle.setId(vehicleId);
        vehicle.setVehicleStatus(VehicleStatusEnum.OCCUPY.getCode());

        vehicleBaseInfoMapper.updateByPrimaryKeySelective(vehicle);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public VehicleAllocationVO detail(Integer id) {
        VehicleRequestAudit vehicleRequestAudit = vehicleRequestAuditMapper.selectByPrimaryKey(id);
        if (null == vehicleRequestAudit) {
            return null;
        }

        VehicleAllocationVO vehicleAllocationVO = new VehicleAllocationVO();
        BeanUtils.copyProperties(vehicleRequestAudit, vehicleAllocationVO);
        VehicleUser vehicleUser = vehicleUserMapper.selectByPrimaryKey(vehicleRequestAudit.getUserId());
        vehicleAllocationVO.setUsername(vehicleUser == null ? Constance.EMPTY_STR : vehicleUser.getUsername());
        int vehicleId = vehicleRequestAudit.getVehicleId();
        VehicleBaseInfo vehicle = vehicleBaseInfoMapper.selectByPrimaryKey(vehicleId);
        vehicleAllocationVO.setModel(vehicle == null ? Constance.EMPTY_STR : vehicle.getModel());
        vehicleAllocationVO.setLicense(vehicle == null ? Constance.EMPTY_STR : vehicle.getLicense());
        // 根据车辆找到对应的电子围栏
        if (vehicle != null) {
            String geoId = geoFenceCarMapper.selectByLicenseid(vehicle.getId().toString());
            GeoFence geoFence = geoFenceMapper.selectBygeoFenceid(geoId);
            vehicleAllocationVO.setGeoFenceName(geoFence == null ? Constance.EMPTY_STR : geoFence.getGeoFenceName());
        }

        return vehicleAllocationVO;
    }
}
