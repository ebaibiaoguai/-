package com.tedu.vehicle.pojo.model;


import lombok.Data;

import java.util.Date;



@Data
public class GeoInsert {

    private String id;//主键

    private String geoFenceName;//围栏名称

    private String geoFenceState;//围栏状态

    private String geoFenceType;//围栏类型

    private String vertexes;//围栏坐标点

    private String geoFenceLength;//围栏长度

    private String latitude;//围栏圆心纬度

    private Double longitude;//围栏圆心经度

    private String radius;//围栏半径

    private Date createTime;//创建时间

    private String createPerson;//创建人

    private String companyID;//企业编号

    private String fence_id;//地理围栏id


}
