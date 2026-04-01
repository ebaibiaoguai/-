package com.tedu.vehicle.pojo.vo;

import com.tedu.vehicle.pojo.model.VehicleBaseInfo;
import lombok.Data;

import java.util.List;


@Data
public class AllocationGeoVo {


    private String id;//围栏id

    private String licenseid;//车辆id

    private String geoFenceName;//围栏名称

    private String geoFenceType;//围栏类型

    private String vehicletype;//车辆类型

    private Integer bindCarNum;//绑定车辆

    private Integer awaitNum;//可用车辆

    private String vertexes;//坐标点

    private Integer geoFenceState;//围栏状态

    private String latitude;//围栏圆心纬度

    private String longitude;//围栏圆心经度

    private String radius;//围栏半径

    private List<VehicleBaseInfo> vehicleList;
}
