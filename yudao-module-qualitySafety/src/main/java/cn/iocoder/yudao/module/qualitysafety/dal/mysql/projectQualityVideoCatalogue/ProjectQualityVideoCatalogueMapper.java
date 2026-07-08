package cn.iocoder.yudao.module.qualitysafety.dal.mysql.projectQualityVideoCatalogue;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.projectQualityVideoCatalogue.vo.ProjectQualityVideoCataloguePageReqVO;
import cn.iocoder.yudao.module.qualitysafety.dal.dataobject.projectQualityVideoCatalogue.ProjectQualityVideoCatalogueDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 项目关联文件影像目录 Mapper
 *
 * @author xu
 */
@Mapper
public interface ProjectQualityVideoCatalogueMapper extends BaseMapperX<ProjectQualityVideoCatalogueDO> {
    default PageResult<ProjectQualityVideoCatalogueDO> selectPage(ProjectQualityVideoCataloguePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ProjectQualityVideoCatalogueDO>()
                .eqIfPresent(ProjectQualityVideoCatalogueDO::getParentId, reqVO.getParentId())
                .eqIfPresent(ProjectQualityVideoCatalogueDO::getProjectId, reqVO.getProjectId())
                .eqIfPresent(ProjectQualityVideoCatalogueDO::getDictType, reqVO.getDictType())
                .likeIfPresent(ProjectQualityVideoCatalogueDO::getName, reqVO.getName())
                .eqIfPresent(ProjectQualityVideoCatalogueDO::getSort, reqVO.getSort())
                .eqIfPresent(ProjectQualityVideoCatalogueDO::getDeleteStatus, reqVO.getDeleteStatus())
                .orderByDesc(ProjectQualityVideoCatalogueDO::getId));
    }
}
