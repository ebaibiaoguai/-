package com.tedu.vehicle.service.impl;

import com.github.pagehelper.PageInfo;
import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.dao.VehicleChargingContractMapper;
import com.tedu.vehicle.pojo.model.VehicleChargingContract;
import com.tedu.vehicle.pojo.request.baseRequest.PageRequestDTO;
import com.tedu.vehicle.pojo.request.queryDto.VehicleChargingContractQueryDTO;
import com.tedu.vehicle.pojo.vo.VehicleChargingContractVO;
import com.tedu.vehicle.service.VehicleChargingContractService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class VehicleChargingContractServiceImpl implements VehicleChargingContractService {
    @Resource
    private VehicleChargingContractMapper vehicleChargingContractMapper;

    @Override
    public PaginationResult<VehicleChargingContractVO> list(Integer page, Integer pageSize, VehicleChargingContractQueryDTO vehicleChargingContractQueryDTO) {
        //加入分页
        new PageRequestDTO(page, pageSize);

        List<VehicleChargingContract> list = vehicleChargingContractMapper.selectByCondition(vehicleChargingContractQueryDTO);
        PageInfo<VehicleChargingContract> pageInfo = new PageInfo<>(list);

        List<VehicleChargingContractVO> vehicleVOList = pageInfo.getList().stream().map(vehicleChargingContract -> {
            VehicleChargingContractVO vehicleChargingContractVO = new VehicleChargingContractVO();
            BeanUtils.copyProperties(vehicleChargingContract, vehicleChargingContractVO);
            return vehicleChargingContractVO;
        }).collect(Collectors.toList());

        return new PaginationResult<>(pageInfo.getTotal(), vehicleVOList);
    }
}
