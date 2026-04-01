package com.tedu.vehicle.service;

import com.tedu.vehicle.common.PaginationResult;
import com.tedu.vehicle.pojo.model.GeoFenceCar;
import com.tedu.vehicle.pojo.request.queryDto.GeoFenceCarQueryDto;
import com.tedu.vehicle.pojo.request.queryDto.GeoFenceQueryDto;
import com.tedu.vehicle.pojo.request.requestDto.GeoCarInfoDTO;
import com.tedu.vehicle.pojo.request.requestDto.GeoInsetDTO;
import com.tedu.vehicle.pojo.vo.AllocationGeoVo;
import com.tedu.vehicle.pojo.vo.GeoFenceVO;


public interface GeoFenceService {


    PaginationResult<GeoFenceVO> list(Integer page, Integer pageSize, GeoFenceQueryDto geoFenceQueryDto);

    void delete(String id) throws Exception;

    void insertCar(GeoCarInfoDTO geoCarInfoDTO) throws Exception;

    void insert(GeoInsetDTO geoInsetDTO) throws Exception;

    void updateGeoStats(String id,String geoFenceState) throws Exception;

    void update(GeoInsetDTO geoInsetDTO) throws Exception;

    void deleteVehicle(String licenseid);

    Object queryEntityByEagleEye(String entity) throws Exception;

    PaginationResult<AllocationGeoVo> allocationGeoQuery(Integer page, Integer pageSize, GeoFenceQueryDto geoFenceQueryDto);

    PaginationResult<GeoFenceCar>  geoCarQuery(Integer page,Integer pageSize,GeoFenceCarQueryDto geoFenceCarQueryDto);

}
