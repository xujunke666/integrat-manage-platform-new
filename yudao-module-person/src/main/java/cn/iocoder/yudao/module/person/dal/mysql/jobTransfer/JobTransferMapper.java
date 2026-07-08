package cn.iocoder.yudao.module.person.dal.mysql.jobTransfer;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.person.controller.admin.jobTransfer.vo.JobTransferPageReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.jobTransfer.JobTransferDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 调岗管理 Mapper
 *
 * @author xu
 */
@Mapper
public interface JobTransferMapper extends BaseMapperX<JobTransferDO> {

    default PageResult<JobTransferDO> selectPage(JobTransferPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<JobTransferDO>()
                .eqIfPresent(JobTransferDO::getTransferType, reqVO.getTransferType())
                .eqIfPresent(JobTransferDO::getProcessStatus,reqVO.getProcessStatus())
                .betweenIfPresent(JobTransferDO::getDeclareDate, reqVO.getDeclareDate())
                .orderByDesc(JobTransferDO::getId));
    }

}
