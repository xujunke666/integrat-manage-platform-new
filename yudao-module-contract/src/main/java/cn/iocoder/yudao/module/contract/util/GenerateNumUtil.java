package cn.iocoder.yudao.module.contract.util;


import cn.idev.excel.util.DateUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Objects;
import java.util.concurrent.TimeUnit;


@Slf4j
@Component
public class GenerateNumUtil {

    @Resource
    private RedisTemplate<String, String> redisTemplate;

    /**
     * 生成项目编号后缀
     *
     * @return
     */
    public String getProjectNumber() {
        int size = 4;
        SimpleDateFormat sdf = new SimpleDateFormat("yyMMddHHmm");
        String orderNumPrefix = "project";

        Date date = new Date();
        String orderSeq = genMinutesSeq(date, orderNumPrefix, size);
        return sdf.format(date) + orderSeq;
    }


    /**
     * @param date   生成的时间
     * @param bizKey
     * @param size
     * @return
     * @throws Exception
     */
    public String genMinutesSeq(Date date, String bizKey, int size) {
        String increaseKey = bizKey + DateUtils.format(date, "yyyyMMddHHmm");

        Long increment = redisTemplate.opsForValue().increment(increaseKey, 1);
        if ((null != increment && increment == 1)) {
            redisTemplate.expire(increaseKey, 2, TimeUnit.MINUTES);
        }
        if (Objects.isNull(increment)) {
            throw new RuntimeException("genTodaySeq,fail");
        }
        String seq = String.valueOf(increment);
        if (seq.length() < size) {
            String format = "%0" + size + "d";
            seq = String.format(format, increment);
        }
        return seq;
    }
}
