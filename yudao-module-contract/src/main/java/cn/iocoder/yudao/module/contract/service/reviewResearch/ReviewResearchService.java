package cn.iocoder.yudao.module.contract.service.reviewResearch;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.module.contract.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.contract.controller.admin.reviewResearch.vo.ReviewResearchPageReqVO;
import cn.iocoder.yudao.module.contract.controller.admin.reviewResearch.vo.ReviewResearchSaveReqVO;
import cn.iocoder.yudao.module.contract.dal.dataobject.reviewResearch.ReviewResearchDO;

import javax.validation.Valid;
import java.util.List;

public interface ReviewResearchService {

    Long createReviewResearch(@Valid ReviewResearchSaveReqVO createReqVO);

    void updateReviewResearch(@Valid ReviewResearchSaveReqVO updateReqVO);

    void deleteReviewResearch(Long id);

    void deleteReviewResearchListByIds(List<Long> ids);

    ReviewResearchDO getReviewResearch(Long id);

    PageResult<ReviewResearchDO> getReviewResearchPage(ReviewResearchPageReqVO pageReqVO);

    CommonResult<String> submitReviewResearchForApproval(LoginUser loginUser, @Valid ReviewResearchSaveReqVO reviewResearchVo);

    void updateStatusAndFormData(String status, String processInstanceId);

}
