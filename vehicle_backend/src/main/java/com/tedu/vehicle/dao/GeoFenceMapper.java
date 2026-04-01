package com.tedu.vehicle.dao;

;

import com.tedu.vehicle.pojo.model.AllocationGeo;
import com.tedu.vehicle.pojo.model.GeoFence;
import com.tedu.vehicle.pojo.model.GeoInsert;
import com.tedu.vehicle.pojo.request.queryDto.GeoFenceQueryDto;
import com.tedu.vehicle.pojo.request.requestDto.GeoInsetDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface GeoFenceMapper {

    List<GeoFence> pageQuery(GeoFenceQueryDto geoFenceQueryDto);

    List<AllocationGeo> allocationGeoQuery(GeoFenceQueryDto geoFenceQueryDto);

    void  deleteByPrimaryKey(String id);

    void insertGeo( GeoInsert geoInsert);

    void updateGeoFence(GeoInsetDTO geoInsert);

    void updateGeoFenceState(String id,String geoFenceState);

    GeoFence selectBygeoFenceid(String id);





}