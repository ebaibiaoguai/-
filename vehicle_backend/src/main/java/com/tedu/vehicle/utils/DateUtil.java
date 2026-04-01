package com.tedu.vehicle.utils;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DateUtil {


    /**
     * 将Date类型转换为字符串
     */
    public static String format(Date date) {
        if (date == null) {
            return null;
        }
        return format(date, "yyyy-MM-dd");
    }

    /**
     * 将Date类型转换为字符串
     */
    public static String format(Date date, String pattern) {
        if (date == null || pattern == null) {
            return null;
        }
        return new SimpleDateFormat(pattern).format(date);
    }

}
