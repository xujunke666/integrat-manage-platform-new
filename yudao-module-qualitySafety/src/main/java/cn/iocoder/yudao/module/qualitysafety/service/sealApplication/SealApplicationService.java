package cn.iocoder.yudao.module.qualitysafety.service.sealApplication;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.sealApplication.vo.SealApplicationPageReqVO;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.sealApplication.vo.SealApplicationRespVO;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.sealApplication.vo.SealApplicationSaveReqVO;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.sealApplication.vo.SealApplicationVo;

import javax.validation.Valid;

public interface SealApplicationService {

    Long createSealApplication(@Valid SealApplicationSaveReqVO createReqVO);

    CommonResult<?> updateSealApplication(SealApplicationSaveReqVO createReqVO);

    CommonResult<?> deleteSealApplication(Long id);

    SealApplicationRespVO getSealApplication(Long id);

    PageResult<SealApplicationRespVO> selectSealApplicationPage(SealApplicationPageReqVO createReqVO);

    CommonResult<String> submitSealApplication(@Valid SealApplicationVo createReqVO);

    void updateStatusAndFormData(String status, String processInstanceId);

    SealApplicationRespVO findByProcessInstanceId(String processInstanceId);
}
