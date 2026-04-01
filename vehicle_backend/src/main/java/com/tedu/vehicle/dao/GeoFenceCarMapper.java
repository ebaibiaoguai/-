package com.tedu.vehicle.dao;


import com.tedu.vehicle.pojo.model.GeoFenceCar;
import com.tedu.vehicle.pojo.request.queryDto.GeoFenceCarQueryDto;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface GeoFenceCarMapper {

    void insertGeoCar( List<Map<String,String>> lists);

    void deleteVehicleInfo(String licenseplate);

    void updateVehicleInfo(Map<String,String> prams);

    List<GeoFenceCar> carInfoListSelect(String licenseid);

    List<GeoFenceCar> geoCarQuery(GeoFenceCarQueryDto geoFenceCarQueryDto);

    List<String> carIDList(String id);

    String selectByLicenseid(String vehicleId);

}