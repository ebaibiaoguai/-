package com.tedu.vehicle.service.impl;

import com.github.pagehelper.PageInfo;
import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.dao.VehicleUserMapper;
import com.tedu.vehicle.enums.ResultCodeEunm;
import com.tedu.vehicle.enums.VehicleUserStatusEnum;
import com.tedu.vehicle.exception.BusinessException;
import com.tedu.vehicle.pojo.model.VehicleUser;
import com.tedu.vehicle.pojo.request.baseRequest.PageRequestDTO;
import com.tedu.vehicle.pojo.request.queryDto.VehicleUserQueryDTO;
import com.tedu.vehicle.pojo.request.requestDto.VehicleUserRequestDTO;
import com.tedu.vehicle.pojo.vo.VehicleUserVO;
import com.tedu.vehicle.service.VehicleUserService;
import com.tedu.vehicle.utils.MD5Utils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class VehicleUserServiceImpl implements VehicleUserService {

    @Resource
    VehicleUserMapper vehicleUserMapper;


    @Override
    @Transactional(rollbackFor = Exception.class)
    public void save(VehicleUserRequestDTO vehicleUserRequestDTO) {
        VehicleUser u = vehicleUserMapper.findUserByPhone(vehicleUserRequestDTO.getPhone());
        if (u != null) {
            throw new BusinessException(ResultCodeEunm.Conflict.getCode(), ResultCodeEunm.Conflict.getMessage());
        }
        VehicleUser vehicleUser = new VehicleUser();
        BeanUtils.copyProperties(vehicleUserRequestDTO, vehicleUser);

        String pwd = MD5Utils.code("123456");
        vehicleUser.setPassword(pwd);
        Date date = new Date();
        vehicleUser.setCreateTime(date);
        Date date2 = new Date(0);
        vehicleUser.setLastLoginTime(date2);
        int num = vehicleUserMapper.insert(vehicleUser);
        if (num <= 0) {
            throw new BusinessException(ResultCodeEunm.UN_AVAILABLE.getCode(), ResultCodeEunm.UN_AVAILABLE.getMessage());
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public VehicleUserVO detail(Integer id) {
        VehicleUser vehicleUser = vehicleUserMapper.selectByPrimaryKey(id);
        if (null == vehicleUser) {
            return null;
        }
        VehicleUserVO vehicleUserVO = new VehicleUserVO();
        BeanUtils.copyProperties(vehicleUser, vehicleUserVO);
        return vehicleUserVO;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Integer id) {
        VehicleUser vehicleUser = vehicleUserMapper.selectByPrimaryKey(id);
        if (vehicleUser.getUsername().equals("123456")){
            throw new BusinessException(ResultCodeEunm.UN_D_USER.getCode(), ResultCodeEunm.UN_D_USER.getMessage());

        }else{
            vehicleUserMapper.deleteByPrimaryKey(id);
        }

    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(Integer id, VehicleUserRequestDTO vehicleUserRequestDTO) {
        VehicleUser vehicleUser = new VehicleUser();
        BeanUtils.copyProperties(vehicleUserRequestDTO, vehicleUser);
        vehicleUser.setId(id);
        if (vehicleUser.getPassword() != null) {
            String pwd = MD5Utils.code(vehicleUser.getPassword());
            vehicleUser.setPassword(pwd);
        }
        int num = vehicleUserMapper.updateByPrimaryKeySelective(vehicleUser);
        if (num <= 0) {
            throw new BusinessException(ResultCodeEunm.UN_AVAILABLE.getCode(), ResultCodeEunm.UN_AVAILABLE.getMessage());
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public PaginationResult<VehicleUserVO> list(Integer page, Integer pageSize, VehicleUserQueryDTO vehicleUserQueryDTO) {
        new PageRequestDTO(page, pageSize);
        List<VehicleUser> list = vehicleUserMapper.selectByCondition(vehicleUserQueryDTO);
        PageInfo<VehicleUser> pageInfo = new PageInfo<>(list);
        List<VehicleUserVO> vehicleUserVOList = pageInfo.getList().stream().map(user -> {
            VehicleUserVO vehicleUserVO = new VehicleUserVO();
            BeanUtils.copyProperties(user, vehicleUserVO);
            return vehicleUserVO;
        }).collect(Collectors.toList());

        return new PaginationResult<>(pageInfo.getTotal(), vehicleUserVOList);

    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateInStatus(List<Integer> idList) {
        if (CollectionUtils.isEmpty(idList)) {
            return;
        }
        for (Integer id : idList) {
            VehicleUser vehicleUser = new VehicleUser();
            vehicleUser.setId(id);
            vehicleUser.setStatus((byte) VehicleUserStatusEnum.INACTIVE.getValue());
            vehicleUserMapper.updateByPrimaryKeySelective(vehicleUser);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateStatus(List<Integer> idList) {
        if (CollectionUtils.isEmpty(idList)) {
            return;
        }
        for (Integer id : idList) {
            VehicleUser vehicleUser = new VehicleUser();
            vehicleUser.setId(id);
            vehicleUser.setStatus((byte) VehicleUserStatusEnum.ACTIVE.getValue());
            vehicleUserMapper.updateByPrimaryKeySelective(vehicleUser);
        }
    }

    @Override
    public void resetPassword(List<Integer> idList) {
        if (CollectionUtils.isEmpty(idList)) {
            return;
        }
        for (Integer id : idList) {
            VehicleUser vehicleUser = new VehicleUser();
            vehicleUser.setId(id);
            String pwd = MD5Utils.code("123456");
            vehicleUser.setPassword(pwd);
            vehicleUserMapper.updateByPrimaryKeySelective(vehicleUser);

        }
    }

    @Override
    public List<VehicleUserVO> selectByuserRole(VehicleUserQueryDTO vehicleUserQueryDTO) {
        List<VehicleUserVO> usersVoList = new ArrayList<>();
        if (vehicleUserQueryDTO.getUserRole() != null) {
            List<VehicleUser> vehicleUsers = vehicleUserMapper.getUserById(vehicleUserQueryDTO.getUserRole());
            for (VehicleUser vehicleUser : vehicleUsers) {
                VehicleUserVO vehicleUserVo = new VehicleUserVO();
                BeanUtils.copyProperties(vehicleUser, vehicleUserVo);
                usersVoList.add(vehicleUserVo);
            }
            return usersVoList;
        } else {
            List<VehicleUser> vehicleUsers = vehicleUserMapper.getAllUsers();
            for (VehicleUser vehicleUser : vehicleUsers) {
                VehicleUserVO vehicleUserVo = new VehicleUserVO();
                BeanUtils.copyProperties(vehicleUser, vehicleUserVo);
                usersVoList.add(vehicleUserVo);
            }
            return usersVoList;
        }

    }
}
