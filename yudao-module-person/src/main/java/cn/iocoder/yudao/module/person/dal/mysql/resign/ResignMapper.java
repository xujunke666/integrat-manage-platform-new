package cn.iocoder.yudao.module.person.dal.mysql.resign;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.person.controller.admin.resign.vo.ResignPageReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.resign.ResignDO;
import cn.iocoder.yudao.module.system.dal.dataobject.dept.DeptDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;

/**
 * 离职审批 Mapper
 *
 * @author xu
 */
@Mapper
public interface ResignMapper extends BaseMapperX<ResignDO> {

    default PageResult<ResignDO> selectPage(ResignPageReqVO reqVO, Collection<Long> deptIds) {
        return selectJoinPage(reqVO, ResignDO.class, new MPJLambdaWrapperX<ResignDO>()
                .selectAll(ResignDO.class)
                .selectAs(DeptDO::getName, ResignDO::getApplicantDept)
                .leftJoin(DeptDO.class, DeptDO::getId, ResignDO::getApplicantDept)
                .betweenIfPresent(ResignDO::getApplicantResignDate, reqVO.getApplicantResignDate())
                // .eqIfPresent(ResignDO::getApplicantDept, reqVO.getApplicantDept())
                .inIfPresent(ResignDO::getApplicantDept, deptIds)
                .eqIfPresent(ResignDO::getResignType, reqVO.getResignType())
                .eqIfPresent(ResignDO::getProcessStatus, reqVO.getProcessStatus())
                .orderByDesc(ResignDO::getId));
    }

}
