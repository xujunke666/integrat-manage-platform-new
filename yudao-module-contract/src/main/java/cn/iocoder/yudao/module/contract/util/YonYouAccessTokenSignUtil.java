package cn.iocoder.yudao.module.contract.util;

import lombok.extern.slf4j.Slf4j;

/**
 * @author shiyi
 * 用友合同的工具类，聚合常用的方法
 * 1.根据租户id 获取动态域名地址
 * 2.通过yonyouClientProperties 获取需要注入的参数对象
 * 3.按照要求对参数进行签名加密 加密后拼接路径后使用hutools工具类的request发送请求
 * 4.接口需要考虑幂等性处理
 * 5.拿到token后存入redis中，设置过期时间为2小时，下次拿可以直接通过redis获取，避免重复请求
 */
@Slf4j
public class YonYouAccessTokenSignUtil {



}
