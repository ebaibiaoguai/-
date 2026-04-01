package com.tedu.vehicle.dao;


import com.tedu.vehicle.pojo.model.WarningRecord;
import com.tedu.vehicle.pojo.request.queryDto.WarningRecordQueryDto;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface WarningRecordMapper {

    List<WarningRecord> pageQuery(WarningRecordQueryDto warningRecordQueryDto);


}