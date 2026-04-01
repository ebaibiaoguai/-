package com.tedu.vehicle.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ResultCodeEunm {

    SUCCESS(200, "success"),
    FAILED(500, "服务错误，请稍后"),

    /**
     * 业务异常，code 从10001开始
     */
    FILE_NOT_FIND(10001, "请选择文件"),
    UPLOAD_ERROR(10002, "上传失败"),
    UN_LOGIN(10003, "未登录，请先登录"),
    Conflict(10004, "该手机号已注册"),
    UN_AVAILABLE(10005, "修改数据库失败，请重试"),
    UN_PHONE(10006, "没有该账号"),
    CREATE_DIR_FAILED(10007,"创建文件夹失败"),
    NOT_FIND_PHONE_TYPE(10008,"没有对应的号码段"),
    NOT_FIND_USER(10009,"没有对应的用户"),
    FAILURE(10010,"登录失败，请检查账号密码"),
    UN_Authorities(10011,"未登录或者登录失效"),
    UN_D_USER(10012, "体验账号不能删除"),
    NOT_REPEAT_DICT_TYPE(10013, "字典类型不能重复"),
    NOT_REPEAT_DICT_ITEM_VALUE(10014, "同一字典类型下的字典值不能重复"),
    UN_FOUND_AuditStatusEnum(10015, "审核状态码参数不正确");


    private Integer code;
    private String message;

}
