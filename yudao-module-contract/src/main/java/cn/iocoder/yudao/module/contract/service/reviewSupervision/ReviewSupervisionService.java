package cn.iocoder.yudao.module.contract.service.reviewSupervision;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.module.contract.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.contract.controller.admin.reviewSupervision.vo.ReviewSupervisionPageReqVO;
import cn.iocoder.yudao.module.contract.controller.admin.reviewSupervision.vo.ReviewSupervisionSaveReqVO;
import cn.iocoder.yudao.module.contract.dal.dataobject.reviewSupervision.ReviewSupervisionDO;

import javax.validation.Valid;
import java.util.List;

public interface ReviewSupervisionService {

    Long createReviewSupervision(@Valid ReviewSupervisionSaveReqVO createReqVO);

    void updateReviewSupervision(@Valid ReviewSupervisionSaveReqVO updateReqVO);

    void deleteReviewSupervision(Long id);

    void deleteReviewSupervisionListByIds(List<Long> ids);

    ReviewSupervisionDO getReviewSupervision(Long id);

    PageResult<ReviewSupervisionDO> getReviewSupervisionPage(ReviewSupervisionPageReqVO pageReqVO);

    CommonResult<String> submitReviewSupervisionForApproval(LoginUser loginUser, @Valid ReviewSupervisionSaveReqVO reviewSupervisionVo);

    void updateStatusAndFormData(String status, String processInstanceId);

}
