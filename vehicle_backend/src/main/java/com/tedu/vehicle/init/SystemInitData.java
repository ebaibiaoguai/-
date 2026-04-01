package com.tedu.vehicle.init;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.RandomUtil;
import com.tedu.vehicle.dao.VehicleChargingContractMapper;
import com.tedu.vehicle.dao.VehicleOrderMapper;
import com.tedu.vehicle.enums.OrderStatusEnum;
import com.tedu.vehicle.pojo.model.VehicleChargingContract;
import com.tedu.vehicle.pojo.model.VehicleOrder;
import com.tedu.vehicle.utils.RandomPhoneNumGenerator;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

/**
 * 初始化订单和合同数据
 */
@Component
public class SystemInitData implements CommandLineRunner {


    private static final int LENGTH = 50;

    @Resource
    private VehicleOrderMapper vehicleOrderMapper;

    @Resource
    private VehicleChargingContractMapper vehicleChargingContractMapper;


    @Override
    public void run(String... args) throws Exception {

        List<VehicleOrder> list = new ArrayList<>();
        for (int i = 0; i < LENGTH; i++) {
            VehicleOrder order = new VehicleOrder();
            order.setBillNo(String.valueOf(IdUtil.getSnowflake(1, 20).nextId()));
            order.setUserId(RandomUtil.randomInt(100000));
            order.setChargeTime(RandomUtil.randomInt(1000));
//            double min, double max, int scale, java.math.RoundingMode roundingMode
            order.setElectPrice(RandomUtil.randomDouble(20, 30, 2, RoundingMode.CEILING));
            if (i > 25) {
                order.setStatus(OrderStatusEnum.SETTLED.getCode());
            } else {
                order.setStatus(OrderStatusEnum.UN_SETTLED.getCode());
            }
            order.setTotalCost(RandomUtil.randomDouble(100, 300, 2, RoundingMode.CEILING));
            order.setCreateTime(new Date());
            order.setUpdateTime(new Date());
            list.add(order);
        }
        vehicleOrderMapper.batchInsert(list);

        List<VehicleChargingContract> vehicleChargingContractList = new ArrayList<>();
        for (int i = 0; i < LENGTH; i++) {
            VehicleChargingContract vehicleChargingContract = new VehicleChargingContract();
            vehicleChargingContract.setDuration(RandomUtil.randomInt(1, 20));
            vehicleChargingContract.setContractNo(UUID.randomUUID().toString().replaceAll("-", ""));
            vehicleChargingContract.setSignTime(DateUtil.offsetMonth(new Date(), RandomUtil.randomInt(-30, -2)));
            vehicleChargingContract.setServicePrice(RandomUtil.randomDouble(100, 300, 2, RoundingMode.CEILING));
            vehicleChargingContract.setCooperativeA("老赵甲方公司");
            vehicleChargingContract.setCooperativeB("老赵乙方公司");
            vehicleChargingContract.setContactPerson("达内教育");
            vehicleChargingContract.setContactPhone(RandomPhoneNumGenerator.generatePhoneNum());
            Date date = new Date();
            vehicleChargingContract.setCreateTime(date);
            vehicleChargingContract.setUpdateTime(date);
            vehicleChargingContractList.add(vehicleChargingContract);
        }
        vehicleChargingContractMapper.batchInsert(vehicleChargingContractList);

    }
}
