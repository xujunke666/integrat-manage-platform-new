package cn.iocoder.yudao.module.contract.service.reviewManagement;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.module.contract.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.contract.controller.admin.reviewManagement.vo.ReviewManagementPageReqVO;
import cn.iocoder.yudao.module.contract.controller.admin.reviewManagement.vo.ReviewManagementSaveReqVO;
import cn.iocoder.yudao.module.contract.dal.dataobject.reviewManagement.ReviewManagementDO;

import javax.validation.Valid;
import java.util.List;

public interface ReviewManagementService {

    Long createReviewManagement(@Valid ReviewManagementSaveReqVO createReqVO);

    void updateReviewManagement(@Valid ReviewManagementSaveReqVO updateReqVO);

    void deleteReviewManagement(Long id);

    void deleteReviewManagementListByIds(List<Long> ids);

    ReviewManagementDO getReviewManagement(Long id);

    PageResult<ReviewManagementDO> getReviewManagementPage(ReviewManagementPageReqVO pageReqVO);

    CommonResult<String> submitReviewManagementForApproval(LoginUser loginUser, @Valid ReviewManagementSaveReqVO reviewManagementVo);

    void updateStatusAndFormData(String status, String processInstanceId);

}
