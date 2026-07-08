package cn.iocoder.yudao.module.qualitysafety.service.projectInformationFill;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.projectInformationFill.vo.ProjectInformationFillPageReqVO;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.projectInformationFill.vo.ProjectInformationFillRespVO;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.projectInformationFill.vo.ProjectInformationFillSaveReqVO;

import javax.validation.Valid;

public interface ProjectInformationFillService {

    Long createProjectInformationFill(@Valid ProjectInformationFillSaveReqVO createReqVO);

    CommonResult<?> updateProjectInformationFill(ProjectInformationFillSaveReqVO createReqVO);

    CommonResult<?> deleteProjectInformationFill(Long id);

    ProjectInformationFillRespVO getProjectInformationFill(Long id);

    PageResult<ProjectInformationFillRespVO> selectProjectInformationFillPageList(ProjectInformationFillPageReqVO createReqVO);

    ProjectInformationFillRespVO getProjectInformationFillByBpmId(String bpmId,String processInstanceId);

    Object submitForApproval(@Valid ProjectInformationFillSaveReqVO updateReqVO);

    void updateStatusAndFormData(String status, String processInstanceId);
}
