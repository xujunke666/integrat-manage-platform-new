package cn.iocoder.yudao.module.system.dal.mysql.safetyprojectvideocatalogue;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.system.controller.admin.safetyprojectvideocatalogue.vo.SafetyProjectVideoCatalogueTemplateListReqVO;
import cn.iocoder.yudao.module.system.dal.dataobject.safetyprojectvideocatalogue.SafetyProjectVideoCatalogueTemplateDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

/**
 * 质量安全目录模板 Mapper
 */
@Mapper
public interface SafetyProjectVideoCatalogueTemplateMapper extends BaseMapperX<SafetyProjectVideoCatalogueTemplateDO> {

    default PageResult<SafetyProjectVideoCatalogueTemplateDO> selectPage(SafetyProjectVideoCatalogueTemplateListReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SafetyProjectVideoCatalogueTemplateDO>()
                .eqIfPresent(SafetyProjectVideoCatalogueTemplateDO::getParentId, reqVO.getParentId())
                .eqIfPresent(SafetyProjectVideoCatalogueTemplateDO::getType, reqVO.getType())
                .eqIfPresent(SafetyProjectVideoCatalogueTemplateDO::getDictType, reqVO.getDictType())
                .likeIfPresent(SafetyProjectVideoCatalogueTemplateDO::getName, reqVO.getName())
                .eqIfPresent(SafetyProjectVideoCatalogueTemplateDO::getSort, reqVO.getSort())
                .eqIfPresent(SafetyProjectVideoCatalogueTemplateDO::getDeleteStatus, reqVO.getDeleteStatus())
                .orderByAsc(SafetyProjectVideoCatalogueTemplateDO::getSort)
                .orderByDesc(SafetyProjectVideoCatalogueTemplateDO::getId));
    }

    /**
     * 按 name 模糊匹配一级菜单（parent_id=0）。 如果是手动填写则使用name进行匹配，模糊匹配容易出错
     */
    default SafetyProjectVideoCatalogueTemplateDO selectRootByName(String name) {
        return selectOne(new LambdaQueryWrapperX<SafetyProjectVideoCatalogueTemplateDO>()
                .eq(SafetyProjectVideoCatalogueTemplateDO::getParentId, SafetyProjectVideoCatalogueTemplateDO.PARENT_ID_ROOT)
                .eq(SafetyProjectVideoCatalogueTemplateDO::getName, name)
                .last("LIMIT 1"));
    }

    /**
     * 按 type 精确匹配一级菜单。 如果项目启动这里的项目类型是 字段项则可以匹配type
     */
    default SafetyProjectVideoCatalogueTemplateDO selectRootByType(String type) {
        return selectOne(new LambdaQueryWrapperX<SafetyProjectVideoCatalogueTemplateDO>()
                .eq(SafetyProjectVideoCatalogueTemplateDO::getParentId, SafetyProjectVideoCatalogueTemplateDO.PARENT_ID_ROOT)
                .eq(SafetyProjectVideoCatalogueTemplateDO::getType, type)
                .last("LIMIT 1"));
    }

    /**
     * 按 parentIds 一次性查所有子节点（BFS 用）。
     */
    default List<SafetyProjectVideoCatalogueTemplateDO> selectListByParentIds(Collection<Long> parentIds) {
        return selectList(SafetyProjectVideoCatalogueTemplateDO::getParentId, parentIds);
    }

}
