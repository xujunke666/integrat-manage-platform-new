package cn.iocoder.yudao.module.person.dal.mysql.change;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.person.controller.admin.change.vo.ChangePageReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.change.ChangeDO;
import cn.iocoder.yudao.module.system.dal.dataobject.dept.DeptDO;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;

/**
 * 人员增减 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface ChangeMapper extends BaseMapperX<ChangeDO> {

    default PageResult<ChangeDO> selectPage(ChangePageReqVO reqVO, Collection<Long> deptIds) {
        MPJLambdaWrapperX<ChangeDO> queryWrapper = new MPJLambdaWrapperX<ChangeDO>()
                .selectAll(ChangeDO.class)
                .selectAs(DeptDO::getName, ChangeDO::getDeptUnitName)
                .leftJoin(DeptDO.class, DeptDO::getId, ChangeDO::getDeptUnitName)
                // .likeIfPresent(ChangeDO::getDeptUnitName, reqVO.getDeptUnitName())
                .inIfPresent(ChangeDO::getDeptUnitName, deptIds)
                .eqIfPresent(ChangeDO::getProcessStatus, reqVO.getProcessStatus())
                .eqIfPresent(ChangeDO::getLabelType, reqVO.getLabelType());
        if (ObjectUtils.isNotEmpty(reqVO.getYearMonth())) {
            String[] split = reqVO.getYearMonth().split("-");
            String searchParam = split[0] + "年" + split[1] + "月";
            queryWrapper.eqIfPresent(ChangeDO::getYearMonth, searchParam);
        }
        return selectJoinPage(reqVO, ChangeDO.class, queryWrapper);
    }

}
