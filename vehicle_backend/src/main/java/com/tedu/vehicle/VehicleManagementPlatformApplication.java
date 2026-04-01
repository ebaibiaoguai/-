package com.tedu.vehicle;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan(basePackages={"com.tedu.vehicle.dao"})
public class VehicleManagementPlatformApplication {

    public static void main(String[] args) {
        SpringApplication.run(VehicleManagementPlatformApplication.class, args);
    }

}
