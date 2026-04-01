package com.tedu.vehicle.service;

import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.pojo.request.queryDto.VehicleDictItemQueryDTO;
import com.tedu.vehicle.pojo.request.requestDto.VehicleDictItemRequestDTO;
import com.tedu.vehicle.pojo.vo.VehicleDictItemVO;

import java.util.List;

public interface VehicleDictItemService {

    void save(VehicleDictItemRequestDTO vehicleDictItemRequestDTO);

    void delete(Integer id);

    void update(Integer id, VehicleDictItemRequestDTO vehicleDictItemRequestDTO);

    VehicleDictItemVO detail(Integer id);

    PaginationResult<VehicleDictItemVO> list(Integer dictId, Integer page, Integer pageSize, VehicleDictItemQueryDTO vehicleDictItemQueryDTO);

    List<VehicleDictItemVO> getDictDataByDictType(String dictType);

}
