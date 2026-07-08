package cn.iocoder.yudao.module.achievement.service.info;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.collection.CollectionUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.achievement.controller.admin.info.vo.AchievementMediaAttachmentVO;
import cn.iocoder.yudao.module.achievement.controller.admin.info.vo.AchievementMediaDeleteReqVO;
import cn.iocoder.yudao.module.achievement.controller.admin.info.vo.AchievementMediaPageReqVO;
import cn.iocoder.yudao.module.achievement.controller.admin.info.vo.AchievementMediaRespVO;
import cn.iocoder.yudao.module.achievement.controller.admin.info.vo.AchievementMediaSaveReqVO;
import cn.iocoder.yudao.module.achievement.dal.dataobject.info.AchievementMediaDO;
import cn.iocoder.yudao.module.achievement.dal.mysql.info.AchievementMediaMapper;
import cn.iocoder.yudao.module.achievement.enums.AchievementMediaTreeTypeEnum;
import cn.iocoder.yudao.module.achievement.enums.StorageTypeEnum;
import cn.iocoder.yudao.module.achievement.util.ProjectUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.PROJECT_FILE_NOT_EXISTS;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.PROJECT_FILE_PROJECT_ID_CANT_MODIFY;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.PROJECT_FILE_STORAGE_YEAR_INVALID;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.PROJECT_FILE_UPLOAD_MEDIAL_COPY_NODE_FAIL;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.PROJECT_ID_CONFLICT;

/**
 * 项目文件 Service 实现类
 *
 * @author wang
 */
@Service
@Validated
public class AchievementMediaServiceImpl implements AchievementMediaService {
    @Value("${yudao.project.file.min-storage-yeare:2000}")
    private Integer minStorageYear;

    @Resource
    private AchievementMediaMapper achievementMediaMapper;

    @Override
    @Transactional(propagation = Propagation.REQUIRED, rollbackFor = Exception.class)
    public List<Long> createFile(AchievementMediaSaveReqVO reqVO) {
        reqVO.setId(null);

        // 校验数据
        validateData(reqVO);

        List<Long> ids = insertFiles(reqVO);
        ids.addAll(createImages(reqVO));

        return ids;
    }

    @Override
    public void updateFile(AchievementMediaSaveReqVO reqVO) {
        // 校验数据
        AchievementMediaDO dbFile = validateData(reqVO);

        // 校验权限

        // 更新
        AchievementMediaDO updateObj = BeanUtils.toBean(reqVO, AchievementMediaDO.class);
        achievementMediaMapper.updateById(updateObj);
    }

    @Override
    public void deleteFile(Long id) {
        // 校验存在
        AchievementMediaDO dbFile = validateFileExists(id);
        // 校验权限
        ProjectUtils.validateProjectExists(dbFile.getProjectId());
        // ProjectPermissionUtils.validateSegmentPermission(dbFile.getProjectId(), dbFile.getSegmentId());
        // 删除
        achievementMediaMapper.deleteById(id);
    }

    private AchievementMediaDO validateData(AchievementMediaSaveReqVO reqVO) {
        AchievementMediaDO file = null;

        if (reqVO.getId() != null) {
            file = validateFileExists(reqVO.getId());
            if (!Objects.equals(file.getProjectId(), reqVO.getProjectId())) {
                throw exception(PROJECT_FILE_PROJECT_ID_CANT_MODIFY);
            }
            // 目录类型和文件分类不允许修改
            reqVO.setTreeType(file.getTreeType());
            reqVO.setFileType(file.getFileType());
        }

        if (reqVO.getStorageType() != null) {
            if (StorageTypeEnum.isPermanent(reqVO.getStorageType())) {
                reqVO.setStorageYear(null);
            } else {
                if (reqVO.getStorageYear() != null && reqVO.getStorageYear() < minStorageYear) {
                    throw exception(PROJECT_FILE_STORAGE_YEAR_INVALID, minStorageYear);
                }
            }
        }

        ProjectUtils.validateProjectExists(reqVO.getProjectId());
        ProjectUtils.validateNodeExists(reqVO.getProjectId(), reqVO.getTreeType(), reqVO.getTreeId());

        return file;
    }

    private AchievementMediaDO validateFileExists(Long id) {
        AchievementMediaDO file = achievementMediaMapper.selectById(id);
        if (file == null) {
            throw exception(PROJECT_FILE_NOT_EXISTS);
        }
        return file;
    }

    private List<Long> insertFiles(AchievementMediaSaveReqVO reqVO) {
        List<AchievementMediaDO> fileList = new ArrayList<>();
        for (AchievementMediaAttachmentVO vo : reqVO.getFiles()) {
            AchievementMediaDO file = BeanUtils.toBean(reqVO, AchievementMediaDO.class);
            file.setFilename(vo.getFilename());
            file.setFileId(vo.getFileId());
            file.setThumbnailId(vo.getThumbnailId());
            fileList.add(file);
        }
        achievementMediaMapper.insertBatch(fileList);

        return CollectionUtils.convertList(fileList, AchievementMediaDO::getId);
    }

    private List<Long> createImages(AchievementMediaSaveReqVO reqVO) {
        List<Long> mediaIds = new ArrayList<>();
        if (CollUtil.isEmpty(reqVO.getImages()) && CollUtil.isEmpty(reqVO.getVideos())) {
            return mediaIds;
        }

        Long mediaTreeId = ProjectUtils.getOrCopyNode(reqVO.getProjectId(), reqVO.getTreeType(), reqVO.getTreeId(), reqVO.getMediaTreeType());
        if (mediaTreeId == null) {
            throw exception(PROJECT_FILE_UPLOAD_MEDIAL_COPY_NODE_FAIL);
        }

        AchievementMediaSaveReqVO mediaVO = new AchievementMediaSaveReqVO();
        mediaVO.setProjectId(reqVO.getProjectId());
        mediaVO.setTreeType(reqVO.getMediaTreeType());
        mediaVO.setStorageYear(reqVO.getStorageYear());
        mediaVO.setStorageType(reqVO.getStorageType());
        mediaVO.setArchiveUnit(reqVO.getArchiveUnit());
        mediaVO.setPersonCharge(reqVO.getPersonCharge());
        mediaVO.setTreeId(mediaTreeId);

        if (CollUtil.isNotEmpty(reqVO.getImages())) {
            mediaVO.setFileType(AchievementMediaTreeTypeEnum.PICTURE.getType());
            mediaVO.setFiles(reqVO.getImages());
            mediaIds.addAll(insertFiles(mediaVO));
        }

        if (CollUtil.isNotEmpty(reqVO.getVideos())) {
            mediaVO.setFileType(AchievementMediaTreeTypeEnum.VIDEO.getType());
            mediaVO.setFiles(reqVO.getVideos());
            mediaIds.addAll(insertFiles(mediaVO));
        }

        return mediaIds;
    }

    @Override
    public AchievementMediaDO getFile(Long id) {
        return achievementMediaMapper.selectById(id);
    }

    @Override
    public AchievementMediaRespVO getFileDetail(Long id) {
        AchievementMediaDO file = getFile(id);
        if (file == null) {
            return null;
        }

        // ProjectPermissionUtils.validateSegmentPermission(file.getProjectId(), file.getSegmentId());
        // BaseDOUtils.setOperator(file);
        AchievementMediaRespVO respVO = BeanUtils.toBean(file, AchievementMediaRespVO.class);
        return respVO;
    }

    @Override
    public PageResult<AchievementMediaRespVO> getFilePage(AchievementMediaPageReqVO pageReqVO) {
        if (pageReqVO.getTreeId() != null) {
            pageReqVO.setTreeIds(ProjectUtils.getChildIds(pageReqVO.getProjectId(), pageReqVO.getTreeType(), pageReqVO.getTreeId()));
        }
        Page<AchievementMediaRespVO> page = new Page<>(pageReqVO.getPageNo(), pageReqVO.getPageSize());
        page = achievementMediaMapper.selectMediaPage(page, pageReqVO);
        PageResult<AchievementMediaRespVO> respVO = new PageResult<>(page.getRecords(), page.getTotal());
        ProjectUtils.setNodeName(respVO.getList());
        return respVO;
    }

    @Override
    public void deleteFiles(AchievementMediaDeleteReqVO reqVO) {
        if (reqVO.getProjectId() == null || CollUtil.isEmpty(reqVO.getFileIds())) {
            return;
        }

        // 校验权限
        ProjectUtils.validateProjectExists(reqVO.getProjectId());

        LambdaQueryWrapperX<AchievementMediaDO> queryWrapper = new LambdaQueryWrapperX<AchievementMediaDO>()
                .eq(AchievementMediaDO::getProjectId, reqVO.getProjectId())
                .in(AchievementMediaDO::getId, reqVO.getFileIds());
        List<AchievementMediaDO> list = achievementMediaMapper.selectList(queryWrapper);
        if (CollUtil.isEmpty(list)) {
            return;
        }
        for (AchievementMediaDO file : list) {
            if (!Objects.equals(reqVO.getProjectId(), file.getProjectId())) {
                throw exception(PROJECT_ID_CONFLICT);
            }
        }

        achievementMediaMapper.delete(new LambdaQueryWrapperX<AchievementMediaDO>()
                .eq(AchievementMediaDO::getProjectId, reqVO.getProjectId())
                .in(AchievementMediaDO::getId, reqVO.getFileIds()));
    }
}
