package com.tedu.vehicle.service.impl;


import com.github.pagehelper.PageInfo;
import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.constant.Constance;
import com.tedu.vehicle.dao.VehicleApprovalRelaMapper;
import com.tedu.vehicle.dao.VehicleUserMapper;
import com.tedu.vehicle.dao.VehicleRequestAuditMapper;
import com.tedu.vehicle.enums.AuditStatusEnum;
import com.tedu.vehicle.pojo.model.VehicleApprovalRela;
import com.tedu.vehicle.pojo.model.VehicleUser;
import com.tedu.vehicle.pojo.model.VehicleRequestAudit;
import com.tedu.vehicle.pojo.request.baseRequest.PageRequestDTO;
import com.tedu.vehicle.pojo.request.queryDto.VehicleRequestAuditQueryDTO;
import com.tedu.vehicle.pojo.request.requestDto.VehicleRequestAuditRequestDTO;
import com.tedu.vehicle.pojo.vo.VehicleRequestAuditVO;
import com.tedu.vehicle.service.VehicleRequestAuditService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.StringJoiner;
import java.util.stream.Collectors;

@Service
public class VehicleRequestAuditServiceImpl implements VehicleRequestAuditService {

    @Resource
    VehicleRequestAuditMapper vehicleRequestAuditMapper;

    @Resource
    VehicleApprovalRelaMapper vehicleApprovalRelaMapper;

    @Resource
    VehicleUserMapper vehicleUserMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void save(VehicleRequestAuditRequestDTO vehicleRequestAuditRequestDTO) {
        VehicleRequestAudit vehicleRequestAudit = new VehicleRequestAudit();
        BeanUtils.copyProperties(vehicleRequestAuditRequestDTO, vehicleRequestAudit);
        vehicleRequestAudit.setAuditStatus(AuditStatusEnum.PENDING.getCode());
        vehicleRequestAuditMapper.insert(vehicleRequestAudit);
        List<Integer> list = vehicleRequestAuditRequestDTO.getUId();
        VehicleApprovalRela vehicleApprovalRela = new VehicleApprovalRela();
        vehicleApprovalRela.setRequestId(vehicleRequestAudit.getId());
        for (int i = 0; i < list.size(); i++) {
            Integer id = list.get(i);
            vehicleApprovalRela.setUserApprovalId(id);
            vehicleApprovalRela.setSort(i);
            if (i == 0) {
                vehicleApprovalRela.setStatus(AuditStatusEnum.USERPENDING.getCode());
            } else {
                vehicleApprovalRela.setStatus(AuditStatusEnum.PENDING.getCode());
            }
            vehicleApprovalRela.setUserApprovalId(id);
            vehicleApprovalRela.setSort(i);
            vehicleApprovalRelaMapper.insert(vehicleApprovalRela);
        }

    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(Integer id, VehicleRequestAuditRequestDTO vehicleRequestAuditRequestDTO) {
        VehicleRequestAudit vehicleRequestAudit = new VehicleRequestAudit();
        BeanUtils.copyProperties(vehicleRequestAuditRequestDTO, vehicleRequestAudit);
        vehicleRequestAudit.setId(id);
        vehicleRequestAuditMapper.updateByPrimaryKeySelective(vehicleRequestAudit);
        vehicleApprovalRelaMapper.deleteByRequestId(id);
        VehicleApprovalRela vehicleApprovalRela = new VehicleApprovalRela();
        vehicleApprovalRela.setRequestId(vehicleRequestAudit.getId());
        List<Integer> list = vehicleRequestAuditRequestDTO.getUId();
        int i = 0;
        int status;
        for (Integer ids : list) {
            vehicleApprovalRela.setUserApprovalId(ids);
            vehicleApprovalRela.setSort(i);
            if (i == 0) {
                status = AuditStatusEnum.USERPENDING.getCode();
            } else {
                status = AuditStatusEnum.PENDING.getCode();
            }
            ++i;
            vehicleApprovalRela.setStatus(status);
            vehicleApprovalRelaMapper.insert(vehicleApprovalRela);
        }
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public VehicleRequestAuditVO detail(Integer id) {
        VehicleRequestAudit vehicleRequestAudit = vehicleRequestAuditMapper.selectByPrimaryKey(id);
        if (null == vehicleRequestAudit) {
            return null;
        }
        VehicleRequestAuditVO vehicleRequestAuditVO = new VehicleRequestAuditVO();
        BeanUtils.copyProperties(vehicleRequestAudit, vehicleRequestAuditVO);
        VehicleUser vehicleUser = vehicleUserMapper.selectByPrimaryKey(vehicleRequestAudit.getUserId());
        vehicleRequestAuditVO.setUsername(vehicleUser == null ? Constance.EMPTY_STR : vehicleUser.getUsername());
        List<Integer> uId = new ArrayList<>();
        List<VehicleApprovalRela> vehicleApprovalUserslist = vehicleApprovalRelaMapper.selectByUserApprovalId(vehicleRequestAudit.getId());
        List<String> userNameList = new ArrayList<>();
        if (!CollectionUtils.isEmpty(vehicleApprovalUserslist)) {
            for (VehicleApprovalRela vehicleApprovalRela : vehicleApprovalUserslist) {
                uId.add(vehicleApprovalRela.getUserApprovalId());
                VehicleUser returnVehicleUser = vehicleUserMapper.selectByPrimaryKey(vehicleApprovalRela.getUserApprovalId());
                userNameList.add(returnVehicleUser == null ? Constance.EMPTY_STR : returnVehicleUser.getUsername());
            }
            StringJoiner sj = new StringJoiner(",");
            for (String username : userNameList) {
                sj.add(username);
            }
            vehicleRequestAuditVO.setApprovalUsername(sj.toString());
        }


        vehicleRequestAuditVO.setUId(uId);
        return vehicleRequestAuditVO;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Integer id) {
        vehicleRequestAuditMapper.deleteByPrimaryKey(id);
        vehicleApprovalRelaMapper.deleteByRequestId(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void revoke(List<Integer> idList) {
        if (CollectionUtils.isEmpty(idList)) {
            return;
        }
        for (Integer id : idList) {
            vehicleRequestAuditMapper.revoke(id);
            vehicleApprovalRelaMapper.deleteByRequestId(id);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public PaginationResult<VehicleRequestAuditVO> list(Integer page, Integer pageSize, VehicleRequestAuditQueryDTO vehicleRequestAuditQueryDTO) {
        //加入分页
        new PageRequestDTO(page, pageSize);
        List<VehicleRequestAudit> list = vehicleRequestAuditMapper.selectByCondition(vehicleRequestAuditQueryDTO);
        PageInfo<VehicleRequestAudit> pageInfo = new PageInfo<>(list);

        List<VehicleRequestAuditVO> vehicleRequestAuditList = pageInfo.getList().stream().map(vehicleRequestAudit -> {
            VehicleRequestAuditVO vehicleRequestAuditVO = new VehicleRequestAuditVO();
            BeanUtils.copyProperties(vehicleRequestAudit, vehicleRequestAuditVO);
            VehicleUser vehicleUser = vehicleUserMapper.selectByPrimaryKey(vehicleRequestAudit.getUserId());
            vehicleRequestAuditVO.setUsername(vehicleUser == null ? Constance.EMPTY_STR : vehicleUser.getUsername());
            List<VehicleApprovalRela> vehicleApprovalRelas = vehicleApprovalRelaMapper.selectByUserApprovalId(vehicleRequestAudit.getId());
            List<String> userNameList = new ArrayList<>();
            if (!CollectionUtils.isEmpty(vehicleApprovalRelas)) {
                for (VehicleApprovalRela requestApprovalUser : vehicleApprovalRelas) {
                    VehicleUser returnVehicleUser = vehicleUserMapper.selectByPrimaryKey(requestApprovalUser.getUserApprovalId());
                    userNameList.add(returnVehicleUser == null ? Constance.EMPTY_STR : returnVehicleUser.getUsername());
                }
                StringJoiner sj = new StringJoiner(",");
                for (String username : userNameList) {
                    sj.add(username);
                }
                vehicleRequestAuditVO.setApprovalUsername(sj.toString());
            }
            return vehicleRequestAuditVO;
        }).collect(Collectors.toList());

        return new PaginationResult<>(pageInfo.getTotal(), vehicleRequestAuditList);
    }
}
