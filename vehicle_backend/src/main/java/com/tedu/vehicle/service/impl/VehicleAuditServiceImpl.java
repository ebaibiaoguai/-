package com.tedu.vehicle.service.impl;

import com.github.pagehelper.PageInfo;
import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.constant.Constance;
import com.tedu.vehicle.dao.VehicleApprovalRelaMapper;
import com.tedu.vehicle.dao.VehicleRequestAuditMapper;
import com.tedu.vehicle.dao.VehicleUserMapper;
import com.tedu.vehicle.enums.AuditStatusEnum;
import com.tedu.vehicle.pojo.model.VehicleApprovalRela;
import com.tedu.vehicle.pojo.model.VehicleApprovalRelaAudit;
import com.tedu.vehicle.pojo.model.VehicleRequestAudit;
import com.tedu.vehicle.pojo.model.VehicleUser;
import com.tedu.vehicle.pojo.request.baseRequest.PageRequestDTO;
import com.tedu.vehicle.pojo.request.requestDto.VehicleAuditRequestDTO;
import com.tedu.vehicle.pojo.vo.VehicleRequestAuditVO;
import com.tedu.vehicle.security.SecurityContextHolder;
import com.tedu.vehicle.service.VehicleAuditService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


@Service
public class VehicleAuditServiceImpl implements VehicleAuditService {

    @Resource
    VehicleRequestAuditMapper vehicleRequestAuditMapper;

    @Resource
    VehicleApprovalRelaMapper vehicleApprovalRelaMapper;


    @Resource
    VehicleUserMapper vehicleUserMapper;

    @Resource
    SecurityContextHolder securityContextHolder;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public PaginationResult<VehicleRequestAuditVO> list(Integer page, Integer pageSize, Integer auditStatus) {
        int userId = securityContextHolder.getUserIdBySecurityContext();
        List<VehicleApprovalRela> ApprovalList = vehicleApprovalRelaMapper.selectByuserIdAndAuditStatus(userId, auditStatus);
        new PageRequestDTO(page, pageSize);
        List<Integer> requestId = new ArrayList<>();
        for (VehicleApprovalRela vehicleApprovalRela : ApprovalList) {
            requestId.add(vehicleApprovalRela.getRequestId());
        }
        if (auditStatus.equals(AuditStatusEnum.USERPENDING.getCode())) {
            auditStatus = AuditStatusEnum.PENDING.getCode();
        }
        List<VehicleRequestAudit> list = vehicleRequestAuditMapper.selectByPrimaryKeyAndStatus(requestId, auditStatus);

        PageInfo<VehicleRequestAudit> pageInfo = new PageInfo<>(list);
        List<VehicleRequestAuditVO> vehicleRequestAuditList = pageInfo.getList().stream().map(vehicleRequestAudit -> {
            VehicleRequestAuditVO vehicleRequestAuditVO = new VehicleRequestAuditVO();
            BeanUtils.copyProperties(vehicleRequestAudit, vehicleRequestAuditVO);
            VehicleUser vehicleUser = vehicleUserMapper.selectByPrimaryKey(vehicleRequestAudit.getUserId());
            vehicleRequestAuditVO.setUsername(vehicleUser == null ? Constance.EMPTY_STR : vehicleUser.getUsername());
            return vehicleRequestAuditVO;
        }).collect(Collectors.toList());

        return new PaginationResult<>(pageInfo.getTotal(), vehicleRequestAuditList);
    }

    @Override
    public void update(VehicleAuditRequestDTO vehicleAuditRequestDTO) {
        int userId = securityContextHolder.getUserIdBySecurityContext();
        List<VehicleApprovalRelaAudit> list = new ArrayList<>();
        if (vehicleAuditRequestDTO.getAuditStatus().equals(AuditStatusEnum.REJECTED.getCode())) {
            VehicleRequestAudit vehicleRequestAudit = new VehicleRequestAudit();
            VehicleRequestAudit v = vehicleRequestAuditMapper.selectByPrimaryKey(vehicleAuditRequestDTO.getId());
            BeanUtils.copyProperties(v, vehicleRequestAudit);
            vehicleRequestAudit.setId(vehicleAuditRequestDTO.getId());
            vehicleRequestAudit.setAuditStatus(AuditStatusEnum.REJECTED.getCode());
            vehicleRequestAudit.setRejectionReason(vehicleAuditRequestDTO.getRejectionReason());
            vehicleRequestAuditMapper.updateByPrimaryKey(vehicleRequestAudit);

            VehicleApprovalRela rau = vehicleApprovalRelaMapper.selectByRequertIdAndUserId(vehicleAuditRequestDTO.getId(), userId);
            VehicleApprovalRela vehicleApprovalRela = new VehicleApprovalRela();
            BeanUtils.copyProperties(rau, vehicleApprovalRela);
            vehicleApprovalRela.setRequestId(vehicleAuditRequestDTO.getId());
            vehicleApprovalRela.setStatus(AuditStatusEnum.REJECTED.getCode());
            vehicleApprovalRelaMapper.updateByPrimaryKey(vehicleApprovalRela);
        }

        if (vehicleAuditRequestDTO.getAuditStatus().equals(AuditStatusEnum.APPROVED.getCode())) {
            list = vehicleRequestAuditMapper.selectByRequestId(vehicleAuditRequestDTO.getId());
            for (int i = 0; i < list.size(); i++) {
                VehicleApprovalRelaAudit vehicleApprovalRelaAudit = list.get(i);
                if (vehicleApprovalRelaAudit.getUserApprovalId() == userId) {
                    int sort = vehicleApprovalRelaAudit.getSort();
                    if (i == list.size() - 1) {
                        VehicleRequestAudit vehicleRequestAudit = new VehicleRequestAudit();
                        VehicleRequestAudit v = vehicleRequestAuditMapper.selectByPrimaryKey(vehicleAuditRequestDTO.getId());
                        BeanUtils.copyProperties(v, vehicleRequestAudit);
                        vehicleRequestAudit.setId(vehicleAuditRequestDTO.getId());
                        vehicleRequestAudit.setAuditStatus(AuditStatusEnum.APPROVED.getCode());
                        vehicleRequestAuditMapper.updateByPrimaryKey(vehicleRequestAudit);
                    } else {
                        VehicleApprovalRela ras = vehicleApprovalRelaMapper.selectByRequertIdAndSort(vehicleAuditRequestDTO.getId(), sort + 1);
                        VehicleApprovalRela vehicleApprovalRela = new VehicleApprovalRela();
                        BeanUtils.copyProperties(ras, vehicleApprovalRela);
                        vehicleApprovalRela.setStatus(AuditStatusEnum.USERPENDING.getCode());
                        vehicleApprovalRelaMapper.updateByPrimaryKey(vehicleApprovalRela);
                    }
                    VehicleApprovalRela rau = vehicleApprovalRelaMapper.selectByRequertIdAndUserId(vehicleAuditRequestDTO.getId(), userId);
                    VehicleApprovalRela vehicleApprovalRela = new VehicleApprovalRela();
                    BeanUtils.copyProperties(rau, vehicleApprovalRela);
                    vehicleApprovalRela.setStatus(AuditStatusEnum.APPROVED.getCode());
                    vehicleApprovalRelaMapper.updateByPrimaryKey(vehicleApprovalRela);
                }
            }
        }

    }
}

