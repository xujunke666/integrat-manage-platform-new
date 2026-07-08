package cn.iocoder.yudao.module.system.service.safetyprojectvideocatalogue;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.system.controller.admin.safetyprojectvideocatalogue.vo.SafetyProjectVideoCatalogueTemplateListReqVO;
import cn.iocoder.yudao.module.system.controller.admin.safetyprojectvideocatalogue.vo.SafetyProjectVideoCatalogueTemplateRespVO;
import cn.iocoder.yudao.module.system.controller.admin.safetyprojectvideocatalogue.vo.SafetyProjectVideoCatalogueTemplateSaveReqVO;
import cn.iocoder.yudao.module.system.dal.dataobject.safetyprojectvideocatalogue.SafetyProjectVideoCatalogueTemplateDO;

import javax.validation.Valid;
import java.util.List;

public interface SafetyProjectVideoCatalogueTemplateService {

    Long createSafetyProjectVideoCatalogueTemplate(@Valid SafetyProjectVideoCatalogueTemplateSaveReqVO createReqVO);

    void updateSafetyProjectVideoCatalogueTemplate(@Valid SafetyProjectVideoCatalogueTemplateSaveReqVO updateReqVO);

    void deleteSafetyProjectVideoCatalogueTemplate(Long id);

    SafetyProjectVideoCatalogueTemplateDO getSafetyProjectVideoCatalogueTemplate(Long id);

    List<SafetyProjectVideoCatalogueTemplateRespVO> getSafetyProjectVideoCatalogueTemplateList(SafetyProjectVideoCatalogueTemplateListReqVO reqVO);

    PageResult<SafetyProjectVideoCatalogueTemplateDO> getSafetyProjectVideoCatalogueTemplatePage(SafetyProjectVideoCatalogueTemplateListReqVO reqVO);

    /**
     * 按项目类型（一级菜单 name LIKE）匹配整棵树（扁平 List），用于项目创建时同步到实例表。
     */
    List<SafetyProjectVideoCatalogueTemplateRespVO> getTreeByProjectCategory(String projectCategory);

    /**
     * 按 type 精确匹配整棵树。
     */
    List<SafetyProjectVideoCatalogueTemplateRespVO> getTreeByType(String type);

}