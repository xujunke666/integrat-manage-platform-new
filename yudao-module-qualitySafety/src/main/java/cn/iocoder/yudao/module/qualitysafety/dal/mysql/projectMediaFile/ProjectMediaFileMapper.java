package cn.iocoder.yudao.module.qualitysafety.dal.mysql.projectMediaFile;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.projectMediaFile.vo.ProjectMediaFilePageReqVO;
import cn.iocoder.yudao.module.qualitysafety.dal.dataobject.projectMediaFile.ProjectMediaFileDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ProjectMediaFileMapper extends BaseMapperX<ProjectMediaFileDO> {

    default PageResult<ProjectMediaFileDO> selectPage(ProjectMediaFilePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ProjectMediaFileDO>()
                .eqIfPresent(ProjectMediaFileDO::getProjectId, reqVO.getProjectId())
                .eqIfPresent(ProjectMediaFileDO::getDirectoryId, reqVO.getDirectoryId())
                .eqIfPresent(ProjectMediaFileDO::getMediaType, reqVO.getMediaType())
                .likeIfPresent(ProjectMediaFileDO::getFileName, reqVO.getFileName())
                .eqIfPresent(ProjectMediaFileDO::getFilePath, reqVO.getFilePath())
                .eqIfPresent(ProjectMediaFileDO::getFileType, reqVO.getFileType())
                .betweenIfPresent(ProjectMediaFileDO::getUploadTime, reqVO.getUploadTime())
                .betweenIfPresent(ProjectMediaFileDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ProjectMediaFileDO::getId));
    }
}
