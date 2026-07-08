package cn.iocoder.yudao.module.contract.service.reviewconSultation;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.module.contract.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.contract.controller.admin.reviewconSultation.vo.ReviewConsultationPageReqVO;
import cn.iocoder.yudao.module.contract.controller.admin.reviewconSultation.vo.ReviewConsultationSaveReqVO;
import cn.iocoder.yudao.module.contract.dal.dataobject.reviewconSultation.ReviewConsultationDO;

import javax.validation.Valid;
import java.util.List;

public interface ReviewConsultationService {

    Long createReviewConsultation(@Valid ReviewConsultationSaveReqVO createReqVO);

    void updateReviewConsultation(@Valid ReviewConsultationSaveReqVO updateReqVO);

    void deleteReviewConsultation(Long id);

    void deleteReviewConsultationListByIds(List<Long> ids);

    ReviewConsultationDO getReviewConsultation(Long id);

    PageResult<ReviewConsultationDO> getReviewConsultationPage(ReviewConsultationPageReqVO pageReqVO);

    CommonResult<String> submitReviewConsultationForApproval(LoginUser loginUser, @Valid ReviewConsultationSaveReqVO reviewConsultationVo);

    void updateStatusAndFormData(String status, String processInstanceId);


}
