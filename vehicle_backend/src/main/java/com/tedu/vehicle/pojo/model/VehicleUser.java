package com.tedu.vehicle.pojo.model;

import lombok.Data;

import java.util.Date;
@Data
public class VehicleUser {
    private Integer id;

    private String username;

    private String password;

    private String email;

    private String phone;

    private Integer age;

    private String gender;

    private Date createTime;

    private Date lastLoginTime;

    private Byte status;

    private Byte userRole;

}