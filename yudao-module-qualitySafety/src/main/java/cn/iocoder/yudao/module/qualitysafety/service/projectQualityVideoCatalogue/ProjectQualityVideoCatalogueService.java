package cn.iocoder.yudao.module.qualitysafety.service.projectQualityVideoCatalogue;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.projectQualityVideoCatalogue.vo.ProjectQualityVideoCataloguePageReqVO;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.projectQualityVideoCatalogue.vo.ProjectQualityVideoCatalogueRespVO;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.projectQualityVideoCatalogue.vo.ProjectQualityVideoCatalogueSaveReqVO;

import javax.validation.Valid;

public interface ProjectQualityVideoCatalogueService {

    Long createProjectQualityVideoCatalogue(@Valid ProjectQualityVideoCatalogueSaveReqVO createReqVO);

    Long submitProjectQualityVideoCatalogue(@Valid ProjectQualityVideoCatalogueSaveReqVO submitReqVO);

    CommonResult<?> updateProjectQualityVideoCatalogue(ProjectQualityVideoCatalogueSaveReqVO createReqVO);

    void deleteProjectQualityVideoCatalogue(Long id);

    ProjectQualityVideoCatalogueRespVO getProjectQualityVideoCatalogue(Long id);

    PageResult<ProjectQualityVideoCatalogueRespVO> selectProjectQualityVideoCataloguePage(ProjectQualityVideoCataloguePageReqVO createReqVO);

}
