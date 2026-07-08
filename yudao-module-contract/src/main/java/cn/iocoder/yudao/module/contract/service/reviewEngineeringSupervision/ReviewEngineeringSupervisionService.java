package cn.iocoder.yudao.module.contract.service.reviewEngineeringSupervision;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.contract.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.contract.controller.admin.reviewEngineeringSupervision.vo.ReviewEngineeringSupervisionPageReqVO;
import cn.iocoder.yudao.module.contract.controller.admin.reviewEngineeringSupervision.vo.ReviewEngineeringSupervisionSaveReqVO;
import cn.iocoder.yudao.module.contract.dal.dataobject.reviewEngineeringSupervision.ReviewEngineeringSupervisionDO;

import javax.validation.Valid;
import java.util.List;

public interface ReviewEngineeringSupervisionService {

    Long createReviewEngineeringSupervision(@Valid ReviewEngineeringSupervisionSaveReqVO createReqVO);

    void updateReviewEngineeringSupervision(@Valid ReviewEngineeringSupervisionSaveReqVO updateReqVO);

    void deleteReviewEngineeringSupervision(Long id);

    void deleteReviewEngineeringSupervisionListByIds(List<Long> ids);

    ReviewEngineeringSupervisionDO getReviewEngineeringSupervision(Long id);

    PageResult<ReviewEngineeringSupervisionDO> getReviewEngineeringSupervisionPage(ReviewEngineeringSupervisionPageReqVO pageReqVO);

    CommonResult<String> createEngineeringSupervision(Long userId, @Valid ReviewEngineeringSupervisionSaveReqVO projectReviewEngineeringSupervisionVo);

    void updateStatusAndFormData(String status, String processInstanceId);
}