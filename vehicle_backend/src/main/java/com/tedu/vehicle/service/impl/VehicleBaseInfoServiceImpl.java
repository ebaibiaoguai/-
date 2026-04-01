package com.tedu.vehicle.service.impl;

import com.github.pagehelper.PageInfo;
import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.dao.VehicleBaseInfoMapper;
import com.tedu.vehicle.dao.VehicleRequestAuditMapper;
import com.tedu.vehicle.enums.AuditStatusEnum;
import com.tedu.vehicle.enums.VehicleStatusEnum;
import com.tedu.vehicle.pojo.model.VehicleBaseInfo;
import com.tedu.vehicle.pojo.model.VehicleRequestAudit;
import com.tedu.vehicle.pojo.request.baseRequest.PageRequestDTO;
import com.tedu.vehicle.pojo.request.queryDto.VehicleBaseInfoQueryDTO;
import com.tedu.vehicle.pojo.request.requestDto.VehicleBaseInfoRequestDTO;
import com.tedu.vehicle.pojo.vo.VehicleVO;
import com.tedu.vehicle.service.VehicleBaseInfoService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class VehicleBaseInfoServiceImpl implements VehicleBaseInfoService {

    @Resource
    VehicleBaseInfoMapper vehicleBaseInfoMapper;


    @Resource
    VehicleRequestAuditMapper vehicleRequestAuditMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void save(VehicleBaseInfoRequestDTO vehicleBaseInfoRequestDTO) {

        VehicleBaseInfo vehicle = new VehicleBaseInfo();
        BeanUtils.copyProperties(vehicleBaseInfoRequestDTO, vehicle);
        Date date = new Date();
        //设置创建时间以及更新时间
        vehicle.setCreateTime(date);
        vehicle.setUpdateTime(date);
        //新增时，设置车辆状态为空闲状态，当分配车时，车辆状态为已占用
        vehicle.setVehicleStatus(VehicleStatusEnum.IDLE.getCode());
        vehicle.setGeocarStatus("2");
        vehicleBaseInfoMapper.insert(vehicle);

    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Integer id) { vehicleBaseInfoMapper.deleteByPrimaryKey(id); }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(Integer id, VehicleBaseInfoRequestDTO vehicleBaseInfoRequestDTO) {
        VehicleBaseInfo vehicle = new VehicleBaseInfo();
        BeanUtils.copyProperties(vehicleBaseInfoRequestDTO, vehicle);
        vehicle.setId(id);
        vehicle.setUpdateTime(new Date());
        vehicleBaseInfoMapper.updateByPrimaryKeySelective(vehicle);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void returnCar(List<Integer> idList) {
        if (CollectionUtils.isEmpty(idList)) {
            return;
        }
        for (Integer id : idList) {
            VehicleRequestAudit vehicleRequestAudit = new VehicleRequestAudit();
            vehicleRequestAudit.setId(id);
            vehicleRequestAudit.setAuditStatus(AuditStatusEnum.END.getCode());
            VehicleRequestAudit v = vehicleRequestAuditMapper.selectByPrimaryKey(id);
            VehicleBaseInfo vehicle = new VehicleBaseInfo();
            vehicle.setId(v.getVehicleId());
            //设置车辆状态为空闲，如果传入的车辆中，有已经是空闲的，也可以直接更新
            vehicle.setVehicleStatus(VehicleStatusEnum.IDLE.getCode());
            vehicleBaseInfoMapper.updateByPrimaryKeySelective(vehicle);
            vehicleRequestAuditMapper.updateByPrimaryKeySelective(vehicleRequestAudit);



        }
    }

    @Override
    public VehicleVO detail(Integer id) {
        VehicleBaseInfo vehicle = vehicleBaseInfoMapper.selectByPrimaryKey(id);
        if(null == vehicle){
            return null;
        }
        VehicleVO vehicleVO = new VehicleVO();
        BeanUtils.copyProperties(vehicle, vehicleVO);
        return vehicleVO;
    }

    @Override
    public PaginationResult<VehicleVO> list(Integer page, Integer pageSize, VehicleBaseInfoQueryDTO vehicleBaseInfoQueryDTO) {
        //加入分页
        new PageRequestDTO(page, pageSize);
        List<VehicleBaseInfo> list = vehicleBaseInfoMapper.selectByCondition(vehicleBaseInfoQueryDTO);
        PageInfo<VehicleBaseInfo> pageInfo = new PageInfo<>(list);

        List<VehicleVO> vehicleVOList = pageInfo.getList().stream().map(vehicle -> {
            VehicleVO vehicleVO = new VehicleVO();
            BeanUtils.copyProperties(vehicle, vehicleVO);
            return vehicleVO;
        }).collect(Collectors.toList());

        return new PaginationResult<>(pageInfo.getTotal(), vehicleVOList);

    }


    @Override
    public PaginationResult<VehicleVO> geoList(Integer page, Integer pageSize, String vehicleType) {
        //加入分页
        new PageRequestDTO(page, pageSize);
        List<VehicleBaseInfo> list = vehicleBaseInfoMapper.selectByConditionForGeo(vehicleType);
        PageInfo<VehicleBaseInfo> pageInfo = new PageInfo<>(list);

        List<VehicleVO> vehicleVOList = pageInfo.getList().stream().map(vehicle -> {
            VehicleVO vehicleVO = new VehicleVO();
            BeanUtils.copyProperties(vehicle, vehicleVO);
            return vehicleVO;
        }).collect(Collectors.toList());

        return new PaginationResult<>(pageInfo.getTotal(), vehicleVOList);

    }

}
