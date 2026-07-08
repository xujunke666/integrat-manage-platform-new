package cn.iocoder.yudao.module.person.dal.mysql.contractChange;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.person.controller.admin.contractChange.vo.ContractChangePageReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.contractChange.ContractChangeDO;
import cn.iocoder.yudao.module.person.dal.dataobject.resign.ResignDO;
import cn.iocoder.yudao.module.system.dal.dataobject.dept.DeptDO;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;

/**
 * 劳动合同续订变更 Mapper
 *
 * @author xu
 */
@Mapper
public interface ContractChangeMapper extends BaseMapperX<ContractChangeDO> {

    default PageResult<ContractChangeDO> selectPage(ContractChangePageReqVO reqVO, Collection<Long> deptIds) {
        MPJLambdaWrapperX<ContractChangeDO> queryWrapper = new MPJLambdaWrapperX<ContractChangeDO>()
                .selectAll(ContractChangeDO.class)
                .selectAs(DeptDO::getName, ContractChangeDO::getDeptUnitName)
                .leftJoin(DeptDO.class, DeptDO::getId, ContractChangeDO::getDeptUnitName)
                .inIfPresent(ResignDO::getApplicantDept, deptIds)
                // .likeIfPresent(ContractChangeDO::getDeptUnitName, reqVO.getDeptUnitName())
                .eqIfPresent(ContractChangeDO::getProcessStatus, reqVO.getProcessStatus())
                .orderByDesc(ContractChangeDO::getId);
        if (ObjectUtils.isNotEmpty(reqVO.getYearMonth())) {
            String[] split = reqVO.getYearMonth().split("-");
            String searchParam = split[0] + "年" + split[1] + "月";
            queryWrapper.eqIfPresent(ContractChangeDO::getYearMonth, searchParam);
        }
        return selectJoinPage(reqVO, ContractChangeDO.class, queryWrapper);
    }

}
