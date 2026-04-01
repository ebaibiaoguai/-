package com.tedu.vehicle.service.impl;


import com.github.pagehelper.PageInfo;
import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.constant.Constance;
import com.tedu.vehicle.dao.VehicleUserMapper;
import com.tedu.vehicle.dao.VehicleRegistrationMapper;
import com.tedu.vehicle.pojo.model.VehicleUser;
import com.tedu.vehicle.pojo.model.VehicleRegistration;
import com.tedu.vehicle.pojo.request.baseRequest.PageRequestDTO;
import com.tedu.vehicle.pojo.request.queryDto.VehicleRegistrationQueryDTO;
import com.tedu.vehicle.pojo.request.requestDto.VehicleRegistrationRequestDTO;
import com.tedu.vehicle.pojo.vo.VehicleRegistrationVO;
import com.tedu.vehicle.security.SecurityContextHolder;
import com.tedu.vehicle.service.VehicleRegistrationService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;


@Service
public class VehicleRegistrationServiceImpl implements VehicleRegistrationService {

    @Resource
    VehicleRegistrationMapper vehicleRegistrationMapper;

    @Resource
    VehicleUserMapper vehicleUserMapper;

    @Resource
    SecurityContextHolder securityContextHolder;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void save(VehicleRegistrationRequestDTO vehicleRegistrationRequestDTO) {
        VehicleRegistration vehicleRegistration = new VehicleRegistration();
        BeanUtils.copyProperties(vehicleRegistrationRequestDTO, vehicleRegistration);
        int userId = securityContextHolder.getUserIdBySecurityContext();
        vehicleRegistration.setUserId(userId);
        vehicleRegistrationMapper.insert(vehicleRegistration);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Integer id) {
        vehicleRegistrationMapper.deleteByPrimaryKey(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(Integer id, VehicleRegistrationRequestDTO vehicleRegistrationRequestDTO) {
        VehicleRegistration vehicleRegistration = new VehicleRegistration();
        BeanUtils.copyProperties(vehicleRegistrationRequestDTO, vehicleRegistration);
        vehicleRegistration.setId(id);
        vehicleRegistrationMapper.updateByPrimaryKeySelective(vehicleRegistration);
    }

    @Override
    public VehicleRegistrationVO detail(Integer id) {
        VehicleRegistration vehicleRegistration = vehicleRegistrationMapper.selectByPrimaryKey(id);
        if (null == vehicleRegistration) {
            return null;
        }
        VehicleRegistrationVO vehicleRegistrationVO = new VehicleRegistrationVO();
        BeanUtils.copyProperties(vehicleRegistration, vehicleRegistrationVO);
        VehicleUser vehicleUser = vehicleUserMapper.selectByPrimaryKey(vehicleRegistration.getUserId());
        vehicleRegistrationVO.setUsername(vehicleUser == null ? Constance.EMPTY_STR : vehicleUser.getUsername());
        return vehicleRegistrationVO;
    }

    @Override
    public PaginationResult<VehicleRegistrationVO> list(Integer page, Integer pageSize, VehicleRegistrationQueryDTO vehicleRegistrationQueryDTO) {
        new PageRequestDTO(page, pageSize);
        List<VehicleRegistration> list = vehicleRegistrationMapper.selectByCondition(vehicleRegistrationQueryDTO);
        PageInfo<VehicleRegistration> pageInfo = new PageInfo<>(list);

        List<VehicleRegistrationVO> vehicleRegistrationList = pageInfo.getList().stream().map(vehicleRegistration -> {
            VehicleRegistrationVO vehicleRegistrationVO = new VehicleRegistrationVO();
            BeanUtils.copyProperties(vehicleRegistration, vehicleRegistrationVO);
            VehicleUser vehicleUser = vehicleUserMapper.selectByPrimaryKey(vehicleRegistration.getUserId());
            vehicleRegistrationVO.setUsername(vehicleUser == null ? Constance.EMPTY_STR : vehicleUser.getUsername());
            return vehicleRegistrationVO;
        }).collect(Collectors.toList());

        return new PaginationResult<>(pageInfo.getTotal(), vehicleRegistrationList);

    }
}
