package com.tedu.vehicle.pojo.model;

import lombok.Data;

import java.util.Date;
import java.util.List;


@Data
public class GeoFence {


    private String id;

    private String geoFenceName;

    private String geoFenceType;

    private String vertexes;

    private String geoFenceLength;

    private Integer geoFenceState;

    private Date createTime;

    private String createPerson;

    private String companyID;

    private String fence_id;

    private String longitude;

    private String latitude;

    private String radius;
    private List<GeoFenceCar> geoFenceCarList;
}
