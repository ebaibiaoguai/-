package com.tedu.vehicle.pojo.model;

import lombok.Data;



@Data
public class WarningRecord {

    private Integer id;

    private String alarmType;

    private String alarmTime;

    private String alarmLocation;

    private String alarmPlace;

    private String alarmDevice;

    private String geoFenceNo;

    private String geoFenceName;

    private String geoFenceCoordinate;

    private String vehicleNo;

    private String driver;

    private Integer alarmLevel;

    private String handleMethod;

}
