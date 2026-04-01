package com.tedu.vehicle.service.impl;

import com.github.pagehelper.PageInfo;
import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.dao.VehicleDictMapper;
import com.tedu.vehicle.enums.DictStatusEnum;
import com.tedu.vehicle.enums.ResultCodeEunm;
import com.tedu.vehicle.exception.BusinessException;
import com.tedu.vehicle.pojo.model.VehicleDict;
import com.tedu.vehicle.pojo.request.baseRequest.PageRequestDTO;
import com.tedu.vehicle.pojo.request.queryDto.VehicleDictQueryDTO;
import com.tedu.vehicle.pojo.request.requestDto.VehicleDictRequestDTO;
import com.tedu.vehicle.pojo.vo.VehicleDictVO;
import com.tedu.vehicle.service.VehicleDictService;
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
public class VehicleDictServiceImpl implements VehicleDictService {

    @Resource
    VehicleDictMapper vehicleDictMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void save(VehicleDictRequestDTO vehicleDictRequestDTO) {

        String dictType = vehicleDictRequestDTO.getDictType();
        VehicleDictQueryDTO vehicleDictQueryDTO = new VehicleDictQueryDTO();
        vehicleDictQueryDTO.setDictType(dictType);
        List<VehicleDict> vehicleDictList = vehicleDictMapper.selectByCondition(vehicleDictQueryDTO);
        if(!CollectionUtils.isEmpty(vehicleDictList)){
            throw new BusinessException(ResultCodeEunm.NOT_REPEAT_DICT_TYPE);
        }
        VehicleDict vehicleDict = new VehicleDict();
        BeanUtils.copyProperties(vehicleDictRequestDTO, vehicleDict);
        Date date = new Date();
        //设置创建时间以及更新时间
        vehicleDict.setCreateTime(date);
        vehicleDict.setUpdateTime(date);
        vehicleDictMapper.insert(vehicleDict);

    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Integer id) {
        vehicleDictMapper.deleteByPrimaryKey(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(Integer id, VehicleDictRequestDTO vehicleDictRequestDTO) {
        //修改字典类型不能重复
        VehicleDictQueryDTO vehicleDictQueryDTO = new VehicleDictQueryDTO();
        vehicleDictQueryDTO.setId(id);
        vehicleDictQueryDTO.setDictType(vehicleDictRequestDTO.getDictType());
        vehicleDictQueryDTO.setSelf("no");
        List<VehicleDict> vehicleDictList = vehicleDictMapper.selectByCondition(vehicleDictQueryDTO);
        if(!CollectionUtils.isEmpty(vehicleDictList)){
            throw new BusinessException(ResultCodeEunm.NOT_REPEAT_DICT_TYPE);
        }
        VehicleDict vehicleDict = new VehicleDict();
        BeanUtils.copyProperties(vehicleDictRequestDTO, vehicleDict);
        vehicleDict.setId(id);
        vehicleDict.setUpdateTime(new Date());
        vehicleDictMapper.updateByPrimaryKeySelective(vehicleDict);
    }



    @Override
    public VehicleDictVO detail(Integer id) {
        VehicleDict vehicleDict = vehicleDictMapper.selectByPrimaryKey(id);
        if (null == vehicleDict) {
            return null;
        }
        VehicleDictVO vehicleDictVO = new VehicleDictVO();
        BeanUtils.copyProperties(vehicleDict, vehicleDictVO);
        return vehicleDictVO;
    }

    @Override
    public PaginationResult<VehicleDictVO> list(Integer page, Integer pageSize, VehicleDictQueryDTO vehicleDictQueryDTO) {
        //加入分页
        new PageRequestDTO(page, pageSize);

        List<Integer> statusList = new ArrayList<>();
        if (null == vehicleDictQueryDTO.getStatus()) {
            statusList.add(DictStatusEnum.ACTIVE.getCode());
            statusList.add(DictStatusEnum.NOT_ACTIVE.getCode());
        } else {
            statusList.add(vehicleDictQueryDTO.getStatus());
        }
        vehicleDictQueryDTO.setStatusList(statusList);

        List<VehicleDict> list = vehicleDictMapper.selectByCondition(vehicleDictQueryDTO);
        PageInfo<VehicleDict> pageInfo = new PageInfo<>(list);

        List<VehicleDictVO> vehicleVOList = pageInfo.getList().stream().map(vehicleDict -> {
            VehicleDictVO vehicleDictVO = new VehicleDictVO();
            BeanUtils.copyProperties(vehicleDict, vehicleDictVO);
            return vehicleDictVO;
        }).collect(Collectors.toList());

        //(page - 1) * pagesize   0,2
        // 2

        return new PaginationResult<>(pageInfo.getTotal(), vehicleVOList);

    }
}
