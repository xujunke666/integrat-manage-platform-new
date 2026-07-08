package cn.iocoder.yudao.module.person.dal.mysql.approval;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.person.controller.admin.approval.vo.ApprovalPageReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.approval.ApprovalDO;
import cn.iocoder.yudao.module.system.dal.dataobject.dept.DeptDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;

/**
 * 聘用报批 Mapper
 *
 * @author xu
 */
@Mapper
public interface ApprovalMapper extends BaseMapperX<ApprovalDO> {

    default PageResult<ApprovalDO> selectPage(ApprovalPageReqVO reqVO, Collection<Long> deptIds) {
        return selectJoinPage(reqVO, ApprovalDO.class, new MPJLambdaWrapperX<ApprovalDO>()
                .selectAll(ApprovalDO.class)
                .selectAs(DeptDO::getName, ApprovalDO::getApplicantUnit)
                .leftJoin(DeptDO.class, DeptDO::getId, ApprovalDO::getApplicantUnit)
                .eqIfPresent(ApprovalDO::getProcessStatus, reqVO.getProcessStatus())
                // .eqIfPresent(ApprovalDO::getApplicantUnit, reqVO.getApplicantUnit())
                .inIfPresent(ApprovalDO::getApplicantUnit, deptIds)
                .eqIfPresent(ApprovalDO::getJobDescription, reqVO.getJobDescription())
                .eqIfPresent(ApprovalDO::getProcessStatus, reqVO.getProcessStatus())
                .orderByDesc(ApprovalDO::getId));
    }

}
