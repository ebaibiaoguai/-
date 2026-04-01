package com.tedu.vehicle.service.impl;

import com.github.pagehelper.PageInfo;
import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.constant.Constance;
import com.tedu.vehicle.dao.VehicleUserMapper;
import com.tedu.vehicle.dao.VehicleInsuranceMapper;
import com.tedu.vehicle.dao.VehicleBaseInfoMapper;
import com.tedu.vehicle.enums.InsuranceStatusEnum;
import com.tedu.vehicle.pojo.model.VehicleUser;
import com.tedu.vehicle.pojo.model.VehicleBaseInfo;
import com.tedu.vehicle.pojo.model.VehicleInsurance;
import com.tedu.vehicle.pojo.request.baseRequest.PageRequestDTO;
import com.tedu.vehicle.pojo.request.queryDto.VehicleInsuranceQueryDTO;
import com.tedu.vehicle.pojo.request.requestDto.VehicleInsuranceRequestDTO;
import com.tedu.vehicle.pojo.vo.VehicleInsuranceVO;
import com.tedu.vehicle.service.VehicleInsuranceService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class VehicleInsuranceServiceImpl implements VehicleInsuranceService {

    @Resource
    VehicleInsuranceMapper vehicleInsuranceMapper;

    @Resource
    VehicleBaseInfoMapper vehicleBaseInfoMapper;

    @Resource
    VehicleUserMapper vehicleUserMapper;


    @Override
    @Transactional(rollbackFor = Exception.class)
    public void save(VehicleInsuranceRequestDTO vehicleInsuranceRequestDTO) {
        VehicleInsurance vehicleInsurance = new VehicleInsurance();
        BeanUtils.copyProperties(vehicleInsuranceRequestDTO, vehicleInsurance);
        Date date = new Date();
        //设置创建时间以及更新时间
        vehicleInsurance.setCreateTime(date);
        vehicleInsurance.setUpdateTime(date);
        vehicleInsuranceMapper.insert(vehicleInsurance);

    }

    @Override
    public VehicleInsuranceVO detail(Integer id) {
        VehicleInsurance vehicleInsurance = vehicleInsuranceMapper.selectByPrimaryKey(id);
        if(null == vehicleInsurance){
            return null;
        }
        VehicleInsuranceVO vehicleInsuranceVO = new VehicleInsuranceVO();
        BeanUtils.copyProperties(vehicleInsurance, vehicleInsuranceVO);

        //TODO   投/被保人姓名
        VehicleBaseInfo vehicle = vehicleBaseInfoMapper.selectByPrimaryKey(vehicleInsurance.getVehicleId());
        if(vehicle != null){
            vehicleInsuranceVO.setBrand(vehicle.getBrand());
        }
        return vehicleInsuranceVO;
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Integer id) {
        vehicleInsuranceMapper.deleteByPrimaryKey(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(Integer id, VehicleInsuranceRequestDTO vehicleInsuranceRequestDTO) {
        VehicleInsurance vehicleInsurance = new VehicleInsurance();
        BeanUtils.copyProperties(vehicleInsuranceRequestDTO, vehicleInsurance);
        vehicleInsurance.setId(id);
        vehicleInsurance.setUpdateTime(new Date());
        vehicleInsuranceMapper.updateByPrimaryKeySelective(vehicleInsurance);

    }


    @Override
    public PaginationResult<VehicleInsuranceVO> list(Integer page, Integer pageSize, VehicleInsuranceQueryDTO vehicleInsuranceQueryDTO) {
        //加入分页
        new PageRequestDTO(page, pageSize);

        List<Integer> statusList = new ArrayList<>();
        if (null == vehicleInsuranceQueryDTO.getStatus()) {
            statusList.add(InsuranceStatusEnum.EXPIRED.getCode());
            statusList.add(InsuranceStatusEnum.VALID.getCode());
        } else {
            statusList.add(vehicleInsuranceQueryDTO.getStatus());
        }
        vehicleInsuranceQueryDTO.setStatusList(statusList);

        List<VehicleInsurance> vehicleInsuranceList = vehicleInsuranceMapper.selectByCondition(vehicleInsuranceQueryDTO);

        PageInfo<VehicleInsurance> pageInfo = new PageInfo<>(vehicleInsuranceList);

        List<VehicleInsuranceVO> vehicleInsuranceVOList = pageInfo.getList().stream().map(vehicleInsurance -> {
            VehicleInsuranceVO vehicleInsuranceVO = new VehicleInsuranceVO();
            BeanUtils.copyProperties(vehicleInsurance, vehicleInsuranceVO);
            VehicleBaseInfo vehicle = vehicleBaseInfoMapper.selectByPrimaryKey(vehicleInsuranceVO.getVehicleId());
            vehicleInsuranceVO.setBrand(vehicle == null ? Constance.EMPTY_STR : vehicle.getBrand());

            Integer applicantId = vehicleInsuranceVO.getApplicantId();
            VehicleUser vehicleUser = vehicleUserMapper.selectByPrimaryKey(applicantId);
            vehicleInsuranceVO.setApplicantName(vehicleUser == null ? Constance.EMPTY_STR : vehicleUser.getUsername());

            Integer insuredId = vehicleInsuranceVO.getInsuredId();
            VehicleUser u = vehicleUserMapper.selectByPrimaryKey(insuredId);
            vehicleInsuranceVO.setInsuredName(u == null ? Constance.EMPTY_STR : u.getUsername());

            return vehicleInsuranceVO;
        }).collect(Collectors.toList());

        return new PaginationResult<>(pageInfo.getTotal(), vehicleInsuranceVOList);

    }
}
