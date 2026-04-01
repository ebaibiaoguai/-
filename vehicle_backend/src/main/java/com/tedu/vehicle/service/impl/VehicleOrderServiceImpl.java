package com.tedu.vehicle.service.impl;

import com.github.pagehelper.PageInfo;
import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.dao.VehicleOrderMapper;
import com.tedu.vehicle.enums.OrderStatusEnum;
import com.tedu.vehicle.pojo.model.VehicleOrder;
import com.tedu.vehicle.pojo.request.baseRequest.PageRequestDTO;
import com.tedu.vehicle.pojo.request.queryDto.VehicleOrderQueryDTO;
import com.tedu.vehicle.pojo.vo.VehicleOrderVO;
import com.tedu.vehicle.service.VehicleOrderService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class VehicleOrderServiceImpl implements VehicleOrderService {

    @Resource
    private VehicleOrderMapper vehicleOrderMapper;

    @Override
    public PaginationResult<VehicleOrderVO> list(Integer page, Integer pageSize, VehicleOrderQueryDTO vehicleOrderQueryDTO) {
        new PageRequestDTO(page, pageSize);

        List<Integer> statusList = new ArrayList<>();
        if (null == vehicleOrderQueryDTO.getStatus()) {
            statusList.add(OrderStatusEnum.SETTLED.getCode());
            statusList.add(OrderStatusEnum.UN_SETTLED.getCode());
        } else {
            statusList.add(vehicleOrderQueryDTO.getStatus());
        }
        vehicleOrderQueryDTO.setStatusList(statusList);

        List<VehicleOrder> orderList = vehicleOrderMapper.selectByCondition(vehicleOrderQueryDTO);

        PageInfo<VehicleOrder> pageInfo = new PageInfo<>(orderList);

        List<VehicleOrderVO> vehicleOrderVOList = pageInfo.getList().stream().map(order -> {
            VehicleOrderVO vehicleOrderVO = new VehicleOrderVO();
            BeanUtils.copyProperties(order, vehicleOrderVO);
            return vehicleOrderVO;
        }).collect(Collectors.toList());

        return new PaginationResult<>(pageInfo.getTotal(), vehicleOrderVOList);
    }

}
