package com.tedu.vehicle.service;

import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.pojo.request.queryDto.WarningRecordQueryDto;
import com.tedu.vehicle.pojo.vo.WarningRecordVO;


public interface WarningRecordService {


     PaginationResult<WarningRecordVO> list(Integer page, Integer pageSize, WarningRecordQueryDto warningRecordQueryDto);


}