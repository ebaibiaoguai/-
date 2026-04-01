package com.tedu.vehicle.service.impl;

import com.github.pagehelper.PageInfo;
import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.dao.VehicleDictItemMapper;
import com.tedu.vehicle.dao.VehicleDictMapper;
import com.tedu.vehicle.enums.DictStatusEnum;
import com.tedu.vehicle.enums.ResultCodeEunm;
import com.tedu.vehicle.exception.BusinessException;
import com.tedu.vehicle.pojo.model.VehicleDict;
import com.tedu.vehicle.pojo.model.VehicleDictItem;
import com.tedu.vehicle.pojo.request.baseRequest.PageRequestDTO;
import com.tedu.vehicle.pojo.request.queryDto.VehicleDictItemQueryDTO;
import com.tedu.vehicle.pojo.request.queryDto.VehicleDictQueryDTO;
import com.tedu.vehicle.pojo.request.requestDto.VehicleDictItemRequestDTO;
import com.tedu.vehicle.pojo.vo.VehicleDictItemVO;
import com.tedu.vehicle.service.VehicleDictItemService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class VehicleDictItemServiceImpl implements VehicleDictItemService {

    @Resource
    VehicleDictItemMapper vehicleDictItemMapper;

    @Resource
    VehicleDictMapper vehicleDictMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void save(VehicleDictItemRequestDTO vehicleDictItemRequestDTO) {
        //查询dict_id  +  dictvalue  唯一
        checkUniqueByDictIdAndDictValue(null, vehicleDictItemRequestDTO, "yes");

        VehicleDictItem vehicleDictItem = new VehicleDictItem();
        BeanUtils.copyProperties(vehicleDictItemRequestDTO, vehicleDictItem);
        Date date = new Date();
        //设置创建时间以及更新时间
        vehicleDictItem.setCreateTime(date);
        vehicleDictItem.setUpdateTime(date);
        vehicleDictItemMapper.insert(vehicleDictItem);

    }

    private void checkUniqueByDictIdAndDictValue(Integer id, VehicleDictItemRequestDTO vehicleDictItemRequestDTO, String self) {
        VehicleDictItemQueryDTO vehicleDictItemQueryDTO = new VehicleDictItemQueryDTO();
        vehicleDictItemQueryDTO.setDictId(vehicleDictItemRequestDTO.getDictId());
        vehicleDictItemQueryDTO.setDictValue(vehicleDictItemRequestDTO.getDictValue());
        vehicleDictItemQueryDTO.setSelf(self);
        if (Objects.nonNull(id)) {
            vehicleDictItemQueryDTO.setId(id);
        }
        List<VehicleDictItem> vehicleDictItems = vehicleDictItemMapper.selectByCondition(vehicleDictItemQueryDTO);
        if (!CollectionUtils.isEmpty(vehicleDictItems)) {
            throw new BusinessException(ResultCodeEunm.NOT_REPEAT_DICT_ITEM_VALUE);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Integer id) {
        vehicleDictItemMapper.deleteByPrimaryKey(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(Integer id, VehicleDictItemRequestDTO vehicleDictItemRequestDTO) {
        checkUniqueByDictIdAndDictValue(id, vehicleDictItemRequestDTO, "no");


        VehicleDictItem vehicleDictItem = new VehicleDictItem();
        BeanUtils.copyProperties(vehicleDictItemRequestDTO, vehicleDictItem);
        vehicleDictItem.setId(id);
        vehicleDictItem.setUpdateTime(new Date());
        vehicleDictItemMapper.updateByPrimaryKeySelective(vehicleDictItem);
    }


    @Override
    public VehicleDictItemVO detail(Integer id) {
        VehicleDictItem vehicleDictItem = vehicleDictItemMapper.selectByPrimaryKey(id);
        if (null == vehicleDictItem) {
            return null;
        }
        VehicleDictItemVO vehicleDictItemVO = new VehicleDictItemVO();
        BeanUtils.copyProperties(vehicleDictItem, vehicleDictItemVO);
        return vehicleDictItemVO;
    }

    @Override
    public PaginationResult<VehicleDictItemVO> list(Integer dictId, Integer page, Integer pageSize, VehicleDictItemQueryDTO vehicleDictItemQueryDTO) {
        //加入分页
        new PageRequestDTO(page, pageSize);

        List<Integer> statusList = new ArrayList<>();
        if (null == vehicleDictItemQueryDTO.getStatus()) {
            statusList.add(DictStatusEnum.ACTIVE.getCode());
            statusList.add(DictStatusEnum.NOT_ACTIVE.getCode());
        } else {
            statusList.add(vehicleDictItemQueryDTO.getStatus());
        }
        vehicleDictItemQueryDTO.setStatusList(statusList);

        //加入字典类型
        vehicleDictItemQueryDTO.setDictId(dictId);

        List<VehicleDictItem> list = vehicleDictItemMapper.selectByCondition(vehicleDictItemQueryDTO);
        PageInfo<VehicleDictItem> pageInfo = new PageInfo<>(list);

        List<VehicleDictItemVO> vehicleVOList = pageInfo.getList().stream().map(vehicleDictItem -> {
            VehicleDictItemVO vehicleDictItemVO = new VehicleDictItemVO();
            BeanUtils.copyProperties(vehicleDictItem, vehicleDictItemVO);
            return vehicleDictItemVO;
        }).collect(Collectors.toList());

        return new PaginationResult<>(pageInfo.getTotal(), vehicleVOList);
    }

    @Override
    public List<VehicleDictItemVO> getDictDataByDictType(String dictType) {
        VehicleDictQueryDTO vehicleDictQueryDTO = new VehicleDictQueryDTO();
        vehicleDictQueryDTO.setDictType(dictType);
        List<VehicleDict> vehicleDicts = vehicleDictMapper.selectByCondition(vehicleDictQueryDTO);
        if (!CollectionUtils.isEmpty(vehicleDicts)) {
            VehicleDictItemQueryDTO vehicleDictItemQueryDTO = new VehicleDictItemQueryDTO();
            vehicleDictItemQueryDTO.setDictId(vehicleDicts.get(0).getId());
            List<VehicleDictItem> vehicleDictItems = vehicleDictItemMapper.selectByCondition(vehicleDictItemQueryDTO);
            return vehicleDictItems.stream().map(vehicleDictItem -> {
                VehicleDictItemVO vehicleDictItemVO = new VehicleDictItemVO();
                BeanUtils.copyProperties(vehicleDictItem, vehicleDictItemVO);
                return vehicleDictItemVO;
            }).collect(Collectors.toList());
        }
        return Collections.emptyList();
    }
}
