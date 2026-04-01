package com.tedu.vehicle.service.impl;


import com.github.pagehelper.PageInfo;
import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.dao.WarningRecordMapper;
import com.tedu.vehicle.pojo.model.WarningRecord;
import com.tedu.vehicle.pojo.request.baseRequest.PageRequestDTO;
import com.tedu.vehicle.pojo.request.queryDto.WarningRecordQueryDto;
import com.tedu.vehicle.pojo.vo.WarningRecordVO;
import com.tedu.vehicle.service.WarningRecordService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class WarningRecordServiceImpl implements WarningRecordService {
    @Resource
    private WarningRecordMapper warningRecordMapper;

    @Override
    public PaginationResult<WarningRecordVO> list(Integer page, Integer pageSize, WarningRecordQueryDto warningRecordQueryDto) {
        //加入分页
        new PageRequestDTO(page, pageSize);

        List<WarningRecord> list = warningRecordMapper.pageQuery(warningRecordQueryDto);
        PageInfo<WarningRecord> pageInfo = new PageInfo<>(list);

        List<WarningRecordVO> warningRecordVOList = pageInfo.getList().stream().map(warningRecord -> {
            WarningRecordVO warningRecordVO = new WarningRecordVO();
            BeanUtils.copyProperties(warningRecord, warningRecordVO);
            return warningRecordVO;
        }).collect(Collectors.toList());

        return new PaginationResult<>(pageInfo.getTotal(), warningRecordVOList);
    }
}
