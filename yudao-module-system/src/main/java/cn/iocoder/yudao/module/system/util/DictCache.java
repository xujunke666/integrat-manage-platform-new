package cn.iocoder.yudao.module.system.util;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.module.system.dal.dataobject.dict.DictDataDO;
import cn.iocoder.yudao.module.system.service.dict.DictDataService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Component
@Slf4j
public class DictCache {

    @Resource
    private DictDataService dictDataService;
    @Resource
    private StringRedisTemplate stringRedisTemplate;

    public static final String KEY_PREFIX = "sys:dict:";
    public static final String KEY_TYPE = "bpm_form_route_type";

    @PostConstruct
    public void init(){
        refresh(KEY_TYPE);
    }

    public void refresh(String dictType, List<String> values) {

        String key = KEY_PREFIX + dictType;

        stringRedisTemplate.delete(key);

        if (CollUtil.isNotEmpty(values)) {
            List<String> validValues = values.stream()
                    .filter(v -> v != null && !v.trim().isEmpty())
                    .collect(Collectors.toList());

            if (CollUtil.isNotEmpty(validValues)) {
                stringRedisTemplate.opsForSet().add(key, validValues.toArray(new String[0]));
            }
        }
    }

    public Set<String> getDictValues(String dictType) {
        String key = KEY_PREFIX + dictType;
        Set<String> values = stringRedisTemplate.opsForSet().members(key);
        System.out.println("Redis read after write = " + values);
        return values != null ? values : Collections.emptySet();
    }

    public void add(String dictType, String value) {
        stringRedisTemplate.opsForSet().add(KEY_PREFIX + dictType, value);
    }

    public void remove(String dictType,String value) {
        stringRedisTemplate.opsForSet().remove(KEY_PREFIX + dictType, value);
    }

    public void refresh(String dictType) {
        List<String> values = dictDataService
                .getDictDataList(CommonStatusEnum.ENABLE.getStatus(), dictType)
                .stream()
                .map(DictDataDO::getRemark)
                .collect(Collectors.toList());

        refresh(dictType, values);
    }

    /**
     * 流程标识：
     * 流程标识是在画流程图时，根据选择不同的业务表单（字典，并且字典写到了redis中-新增/删除/修改都是实时刷新），来设计不同的流程，走不同的流程。
     * 发起流程后，可从reids中获取流程标识，防止前端更新流程标识后，后端也要改代码来调整流程标识，做到动态获取。
     * 比如：合同模块中会多个表单，每个表单有自己的审批流程。
     */
    public Boolean isExist(String processKey) {
        Set<String> redisKeys = getDictValues(KEY_TYPE);
        log.info("从redis中没有获取到流程标识，也就是没有对应的流程模板");
        return redisKeys != null && redisKeys.contains(processKey);
    }

}
