package cn.iocoder.yudao.module.project.util;

import cn.hutool.core.date.DateUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

@Slf4j
@Component("projectGenerateNumberUtil")
public class GenerateNumberUtil {

    @Resource
    private RedisTemplate<String, String> redisTemplate;

    public String getProjectNumber() {
        int size = 4;
        SimpleDateFormat sdf = new SimpleDateFormat("yyMMddHHmm");
        String orderNumPrefix = "project";

        Date date = new Date();
        String orderSeq = genMinutesSeq(date, orderNumPrefix, size);
        return sdf.format(date) + orderSeq;
    }

    public String genMinutesSeq(Date date, String bizKey, int size) {
        String increaseKey = bizKey + DateUtil.format(date, "yyyyMMddHHmm");

        Long increment = redisTemplate.opsForValue().increment(increaseKey, 1);
        if ((null != increment && increment == 1)) {
            redisTemplate.expire(increaseKey,2, TimeUnit.MINUTES);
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
