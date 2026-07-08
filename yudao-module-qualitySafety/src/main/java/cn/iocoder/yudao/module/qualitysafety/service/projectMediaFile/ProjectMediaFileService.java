package cn.iocoder.yudao.module.qualitysafety.service.projectMediaFile;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.projectMediaFile.vo.ProjectMediaFilePageReqVO;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.projectMediaFile.vo.ProjectMediaFileRespVO;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.projectMediaFile.vo.ProjectMediaFileSaveReqVO;

public interface ProjectMediaFileService {

    Long createProjectMediaFile(ProjectMediaFileSaveReqVO createReqVO);

    Long updateProjectMediaFile(ProjectMediaFileSaveReqVO createReqVO);

    void deleteProjectMediaFile(Long id);

    ProjectMediaFileRespVO getProjectMediaFile(Long id);

    PageResult<ProjectMediaFileRespVO> selectProjectMediaFilePage(ProjectMediaFilePageReqVO createReqVO);

}
