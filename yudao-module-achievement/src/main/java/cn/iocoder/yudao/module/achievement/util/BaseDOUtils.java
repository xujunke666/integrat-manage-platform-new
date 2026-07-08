package cn.iocoder.yudao.module.achievement.util;

import cn.iocoder.yudao.framework.datapermission.core.util.DataPermissionUtils;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import cn.iocoder.yudao.module.system.api.user.dto.AdminUserRespDTO;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.math.NumberUtils;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * BaseDO相关工具类
 *
 * @author wang
 */
@Component
public class BaseDOUtils {
    private static AdminUserApi adminUserApi;

    @Resource
    public void setAdminUserApi(AdminUserApi api) {
        BaseDOUtils.adminUserApi = api;
    }

    public static void setCreator(BaseDO entity) {
        if (entity == null || StringUtils.isBlank(entity.getCreator())) {
            return;
        }

        entity.setCreator(getNickname(entity.getCreator()));
    }

    public static void setUpdater(BaseDO entity) {
        if (entity == null || StringUtils.isBlank(entity.getUpdater())) {
            return;
        }

        entity.setUpdater(getNickname(entity.getUpdater()));
    }

    public static void setOperator(BaseDO entity) {
        if (entity == null) {
            return;
        }

        boolean sameOperator = Objects.equals(entity.getCreator(), entity.getUpdater());
        setCreator(entity);
        if (sameOperator) {
            entity.setUpdater(entity.getCreator());
        } else {
            setUpdater(entity);
        }
    }

    public static <T extends BaseDO> void setCreators(List<T> entityList) {
        if (CollectionUtils.isEmpty(entityList)) {
            return;
        }

        Map<String, String> userMap = new HashMap<>();
        for (BaseDO entity : entityList) {
            if (entity == null || StringUtils.isBlank(entity.getCreator())) {
                continue;
            }

            String nickName = getNickname(userMap, entity.getCreator());
            if (nickName != null) {
                entity.setCreator(nickName);
            }
        }
    }

    public static <T extends BaseDO> void setUpdaterList(List<T> entityList) {
        if (CollectionUtils.isEmpty(entityList)) {
            return;
        }

        Map<String, String> userMap = new HashMap<>();
        for (BaseDO entity : entityList) {
            if (entity == null || StringUtils.isBlank(entity.getUpdater())) {
                continue;
            }

            String nickName = getNickname(userMap, entity.getUpdater());
            if (nickName != null) {
                entity.setUpdater(nickName);
            }
        }
    }

    public static <T extends BaseDO> void setOperatorList(List<T> entityList) {
        if (CollectionUtils.isEmpty(entityList)) {
            return;
        }

        Map<String, String> userMap = new HashMap<>();
        for (BaseDO entity : entityList) {
            if (entity == null) {
                continue;
            }

            boolean sameOperator = Objects.equals(entity.getCreator(), entity.getUpdater());
            if (StringUtils.isNotBlank(entity.getCreator())) {
                String nickName = getNickname(userMap, entity.getCreator());
                if (nickName != null) {
                    entity.setCreator(nickName);
                }
            }

            if (sameOperator) {
                entity.setUpdater(entity.getCreator());
            } else {
                String nickName = getNickname(userMap, entity.getUpdater());
                if (nickName != null) {
                    entity.setUpdater(nickName);
                }
            }
        }
    }

    public static String getNickname(Map<String, String> userMap, String id) {
        if (!userMap.containsKey(id)) {
            AdminUserRespDTO user = getUser(NumberUtils.toLong(id, 0));
            if (user != null) {
                userMap.put(id, user.getNickname());
            } else {
                userMap.put(id, null);
            }
        }

        return userMap.get(id);
    }

    public static String getNickname(String id) {
        AdminUserRespDTO user = getUser(NumberUtils.toLong(id, 0));
        return user == null ? id : user.getNickname();
    }

    public static void clearOperateInfo(BaseDO baseDO) {
        if (baseDO == null) {
            return;
        }

        baseDO.setCreator(null);
        baseDO.setCreateTime(null);
        baseDO.setUpdater(null);
        baseDO.setUpdateTime(null);
    }

    public static void resetOperateName(BaseDO baseDO) {
        if (baseDO == null) {
            return;
        }

        baseDO.setCreator(SecurityFrameworkUtils.getLoginUserNickname());
        baseDO.setCreateTime(null);
        baseDO.setUpdater(SecurityFrameworkUtils.getLoginUserNickname());
        baseDO.setUpdateTime(null);
    }

    private static AdminUserRespDTO getUser(Long id) {
        return DataPermissionUtils.executeIgnore(() -> adminUserApi.getUser(id));
    }
}
