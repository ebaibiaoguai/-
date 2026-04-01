package com.tedu.vehicle.pojo.model;

import lombok.Data;

import java.util.List;


@Data
public class AllocationCarInfo {


    private String id;//围栏id

    private String licenseid;//车辆id

    private String vehiclebrand;//车辆品牌

    private String geoFenceType;//围栏类型

    private String vehicletype;//车辆类型

    private String vehicleStatus;//车辆状态

}
