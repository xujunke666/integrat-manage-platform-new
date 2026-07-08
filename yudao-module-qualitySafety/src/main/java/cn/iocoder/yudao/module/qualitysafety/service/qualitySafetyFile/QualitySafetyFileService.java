package cn.iocoder.yudao.module.qualitysafety.service.qualitySafetyFile;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.qualitySafetyFile.vo.QualitySafetyFilePageReqVO;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.qualitySafetyFile.vo.QualitySafetyFileRespVO;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.qualitySafetyFile.vo.QualitySafetyFileSaveReqVO;

import javax.validation.Valid;

public interface QualitySafetyFileService {

    Long createQualitySafetyFile(@Valid QualitySafetyFileSaveReqVO createReqVO);

    CommonResult<?> updateQualitySafetyFile(QualitySafetyFileSaveReqVO createReqVO);

    CommonResult<?> deleteQualitySafetyFile(Long id);

    QualitySafetyFileRespVO getQualitySafetyFile(Long id);

    PageResult<QualitySafetyFileRespVO> selectQualitySafetyFilePage(QualitySafetyFilePageReqVO createReqVO);

    Long submitQualitySafetyFile(QualitySafetyFileSaveReqVO submitReqVO);

}
