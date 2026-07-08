package cn.iocoder.yudao.module.qualitysafety.service.qualitySafetyFile;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.mybatis.core.util.MyBatisUtils;
import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.qualitySafetyFile.vo.QualitySafetyFilePageReqVO;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.qualitySafetyFile.vo.QualitySafetyFileRespVO;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.qualitySafetyFile.vo.QualitySafetyFileSaveReqVO;
import cn.iocoder.yudao.module.qualitysafety.dal.dataobject.projectMediaFile.ProjectMediaFileDO;
import cn.iocoder.yudao.module.qualitysafety.dal.dataobject.projectQualityVideoCatalogue.ProjectQualityVideoCatalogueDO;
import cn.iocoder.yudao.module.qualitysafety.dal.dataobject.qualitySafetyFile.QualitySafetyFileDO;
import cn.iocoder.yudao.module.qualitysafety.dal.mysql.projectMediaFile.ProjectMediaFileMapper;
import cn.iocoder.yudao.module.qualitysafety.dal.mysql.projectQualityVideoCatalogue.ProjectQualityVideoCatalogueMapper;
import cn.iocoder.yudao.module.qualitysafety.dal.mysql.qualitySafetyFile.QualitySafetyFileMapper;
import cn.iocoder.yudao.module.qualitysafety.service.projectMediaFile.ProjectMediaFileServiceImpl;
import cn.iocoder.yudao.module.qualitysafety.util.ProcessStatusEnum;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.*;

import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;

@Slf4j
@Service
public class QualitySafetyFileServiceImpl implements QualitySafetyFileService {

    @Resource
    private QualitySafetyFileMapper qualitySafetyFileMapper;

    @Resource
    private ProjectQualityVideoCatalogueMapper projectQualityVideoCatalogueMapper;

    @Resource
    private ProjectMediaFileMapper projectMediaFileMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createQualitySafetyFile(QualitySafetyFileSaveReqVO createReqVO) {
        List<ProjectMediaFileDO> mediaFileList = new ArrayList<>();
        List<QualitySafetyFileDO> qualitySafetyFileList = new ArrayList<>();

        if (ObjectUtils.isNotEmpty(createReqVO.getFilePathList())) {
            processFilePathList(createReqVO, mediaFileList, qualitySafetyFileList);
        } else {
            qualitySafetyFileList.add(createQualitySafetyFile(createReqVO, null));
        }

        qualitySafetyFileMapper.insert(qualitySafetyFileList);

        if (ObjectUtils.isNotEmpty(mediaFileList)) {
            Long newDirectoryId = copyAncestorPathAndGetNewId(createReqVO);
            if (newDirectoryId != 0L) {
                mediaFileList.forEach(item -> item.setDirectoryId(newDirectoryId));
                projectMediaFileMapper.insertBatch(mediaFileList);
            } else {
                throw new RuntimeException("未能找到目标节点的新ID，请检查数据");
            }
        }
        // 返回新建文件的主键 id(取第一条;空列表返回 null,前端会处理为失败)
        if (qualitySafetyFileList.isEmpty()) {
            return null;
        }
        return qualitySafetyFileList.get(0).getId();
    }

    private void processFilePathList(QualitySafetyFileSaveReqVO createReqVO,
                                     List<ProjectMediaFileDO> mediaFileList,
                                     List<QualitySafetyFileDO> qualitySafetyFileList) {
        Iterator<Map<String, Object>> iterator = createReqVO.getFilePathList().iterator();
        while (iterator.hasNext()) {
            Map<String, Object> fileMap = iterator.next();
            JSONObject jsonObject = convertToJsonObject(fileMap);
            String fileName = jsonObject.getString("name");

            Integer mediaType = getMediaType(fileName);
            if (mediaType != null) {
                mediaFileList.add(createProjectMediaFile(createReqVO, jsonObject, mediaType));
                iterator.remove();
            } else {
                qualitySafetyFileList.add(createQualitySafetyFile(createReqVO, jsonObject));
            }
        }
    }

    private JSONObject convertToJsonObject(Map<String, Object> fileMap) {
        if (fileMap instanceof JSONObject) {
            return (JSONObject) fileMap;
        }
        return new JSONObject(fileMap);
    }

    private Integer getMediaType(String fileName) {
        if (isImage(fileName)) {
            return 0;
        } else if (isVideo(fileName)) {
            return 1;
        }
        return null;
    }

    private ProjectMediaFileDO createProjectMediaFile(QualitySafetyFileSaveReqVO createReqVO,
                                                      JSONObject jsonObject,
                                                      Integer mediaType) {
        String fileName = jsonObject.getString("name");
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();

        ProjectMediaFileDO mediaFile = new ProjectMediaFileDO();
        mediaFile.setDirectoryId(createReqVO.getDirectoryId());
        mediaFile.setFilePath(JSON.toJSONString(jsonObject));
        mediaFile.setFileType("工程影像");
        mediaFile.setFileName(fileName);
        mediaFile.setMediaType(mediaType);
        mediaFile.setProjectId(createReqVO.getProjectId());
        mediaFile.setUploadTime(createReqVO.getUploadTime());

        if (loginUser != null) {
            mediaFile.setCreator(String.valueOf(loginUser.getId()));
            mediaFile.setUpdater(String.valueOf(loginUser.getId()));
        }
        mediaFile.setDeleted(false);

        return mediaFile;
    }

    private QualitySafetyFileDO createQualitySafetyFile(QualitySafetyFileSaveReqVO createReqVO,
                                                        JSONObject jsonObject) {
        QualitySafetyFileDO file = BeanUtils.toBean(createReqVO, QualitySafetyFileDO.class);
        file.setCreateTime(LocalDateTime.now());
        file.setCreator(SecurityFrameworkUtils.getLoginUserNickname());
        file.setStatus(ProcessStatusEnum.PENDING_SUBMIT.getDesc());

        if (jsonObject != null) {
            file.setFileName(jsonObject.getString("name"));
            file.setFilePath(JSON.toJSONString(Collections.singletonList(jsonObject)));
        }

        return file;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CommonResult<?> updateQualitySafetyFile(QualitySafetyFileSaveReqVO updateReqVO) {
        if (ObjectUtil.isEmpty(qualitySafetyFileMapper.selectById(updateReqVO.getId()))) {
            return CommonResult.error("暂无此条数据");
        }
        QualitySafetyFileDO bean = BeanUtils.toBean(updateReqVO, QualitySafetyFileDO.class);
        if (ObjectUtils.isNotEmpty(updateReqVO.getFilePathList())) {
            bean.setFilePath(JSON.toJSONString(updateReqVO.getFilePathList()));
        }
        qualitySafetyFileMapper.updateById(bean);
        return CommonResult.success("修改成功");
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CommonResult<?> deleteQualitySafetyFile(Long id) {
        if (ObjectUtil.isEmpty(qualitySafetyFileMapper.selectById(id))) {
            return CommonResult.error("该条数据不存在");
        }
        qualitySafetyFileMapper.deleteById(id);
        return CommonResult.success("删除成功");
    }

    @Override
    public QualitySafetyFileRespVO getQualitySafetyFile(Long id) {
        QualitySafetyFileDO qualitySafetyFileDO = qualitySafetyFileMapper.selectById(id);
        QualitySafetyFileRespVO vo = BeanUtils.toBean(qualitySafetyFileDO, QualitySafetyFileRespVO.class);
        if (ObjectUtils.isNotEmpty(vo.getFilePath())) {
            try {
                List<JSONObject> filePathList = JSON.parseArray(vo.getFilePath(), JSONObject.class);
                if (!filePathList.isEmpty()) {
                    vo.setFileName(filePathList.get(0).getString("name"));
                    vo.setFileUrl(filePathList.get(0).getString("url"));
                }
            } catch (Exception e) {
                log.warn("解析文件路径失败", e);
            }
        }
        return vo;
    }

    @Override
    public PageResult<QualitySafetyFileRespVO> selectQualitySafetyFilePage(QualitySafetyFilePageReqVO pageReqVO) {
        LambdaQueryWrapper<QualitySafetyFileDO> queryWrapper = new LambdaQueryWrapper<>();
        if (ObjectUtils.isNotEmpty(pageReqVO.getProjectId())) {
            queryWrapper.eq(QualitySafetyFileDO::getProjectId, pageReqVO.getProjectId());
        }
        if (StringUtils.isNotEmpty(pageReqVO.getFileName())) {
            queryWrapper.like(QualitySafetyFileDO::getFileName, pageReqVO.getFileName());
        }
        if (ObjectUtils.isNotEmpty(pageReqVO.getDirectoryId())) {
            queryWrapper.in(QualitySafetyFileDO::getDirectoryId, getMenuCondition(pageReqVO.getDirectoryId()));
        }
        if (ObjectUtils.isNotEmpty(pageReqVO.getPersonInCharge())) {
            queryWrapper.like(QualitySafetyFileDO::getPersonInCharge, pageReqVO.getPersonInCharge());
        }
        if (ObjectUtils.isNotEmpty(pageReqVO.getStatus())) {
            queryWrapper.eq(QualitySafetyFileDO::getStatus, pageReqVO.getStatus());
        }
        queryWrapper.eq(QualitySafetyFileDO::getDeleted, false);
        queryWrapper.orderByDesc(QualitySafetyFileDO::getCreateTime);
        IPage<QualitySafetyFileDO> page = MyBatisUtils.buildPage(pageReqVO);
        IPage<QualitySafetyFileDO> qualitySafetyFileDOIPage = qualitySafetyFileMapper.selectPage(page, queryWrapper);
        List<QualitySafetyFileRespVO> voList = BeanUtils.toBean(qualitySafetyFileDOIPage.getRecords(), QualitySafetyFileRespVO.class);
        voList.forEach(vo -> {
            if (ObjectUtils.isNotEmpty(vo.getFilePath())) {
                try {
                    List<JSONObject> filePathList = JSON.parseArray(vo.getFilePath(), JSONObject.class);
                    vo.setFilePathList(filePathList);
                    if (!filePathList.isEmpty()) {
                        vo.setFileName(filePathList.get(0).getString("name"));
                        vo.setFileUrl(filePathList.get(0).getString("url"));
                    }
                } catch (Exception e) {
                    log.warn("解析文件路径失败", e);
                }
            }
        });
        return new PageResult<>(voList, qualitySafetyFileDOIPage.getTotal());
    }

    @Override
    public Long submitQualitySafetyFile(QualitySafetyFileSaveReqVO submitReqVO) {
        if (ObjectUtil.isEmpty(qualitySafetyFileMapper.selectById(submitReqVO.getId()))) {
            throw new RuntimeException("暂无此条数据");
        }
        QualitySafetyFileDO bean = BeanUtils.toBean(submitReqVO, QualitySafetyFileDO.class);
        bean.setStatus(ProcessStatusEnum.STAG.getDesc());
        qualitySafetyFileMapper.updateById(bean);
        return bean.getId();
    }

    private Set<Long> getMenuCondition(Long directoryId) {
        if (directoryId == null) {
            return Collections.emptySet();
        }
        Set<Long> directoryIds = convertSet(getChildMenuList(Collections.singleton(directoryId)), ProjectQualityVideoCatalogueDO::getId);
        directoryIds.add(directoryId); // 包括自身
        return directoryIds;
    }

    public List<ProjectQualityVideoCatalogueDO> getChildMenuList(Collection<Long> ids) {
        List<ProjectQualityVideoCatalogueDO> children = new LinkedList<>();
        // 遍历每一层
        Collection<Long> parentIds = ids;
        for (int i = 0; i < Short.MAX_VALUE; i++) { // 使用 Short.MAX_VALUE 避免 bug 场景下，存在死循环
            // 查询当前层，所有的子部门
            List<ProjectQualityVideoCatalogueDO> categories = projectQualityVideoCatalogueMapper
                    .selectList(ProjectQualityVideoCatalogueDO::getParentId, parentIds);
            // 1. 如果没有子部门，则结束遍历
            if (CollUtil.isEmpty(categories)) {
                break;
            }
            // 2. 如果有子部门，继续遍历
            children.addAll(categories);
            parentIds = convertSet(categories, ProjectQualityVideoCatalogueDO::getId);
        }
        return children;
    }

    public static boolean isImage(String fileName) {
        return ProjectMediaFileServiceImpl.isImage(fileName);
    }

    public static boolean isVideo(String fileName) {
        return ProjectMediaFileServiceImpl.isVideo(fileName);
    }

    @Transactional(rollbackFor = Exception.class)
    public Long copyAncestorPathAndGetNewId(QualitySafetyFileSaveReqVO createReqVO) {
        List<ProjectQualityVideoCatalogueDO> ancestors = getAncestorsFromRoot(createReqVO);
        if (ancestors.isEmpty()) {
            return 0L;
        }

        // 1. 先检查目标项目下是否已存在完整的目录路径
        Long existingTargetId = findExistingDirectoryPath(createReqVO, ancestors);
        if (existingTargetId != null) {
            log.info("目录路径已存在，直接返回现有ID: {}", existingTargetId);
            return existingTargetId;
        }

        // 2. 不存在则执行插入操作
        Map<Long, Long> oldIdToNewId = new HashMap<>();
        oldIdToNewId.put(0L, 0L);
        Long newTargetId = null;

        for (ProjectQualityVideoCatalogueDO node : ancestors) {
            // 检查当前层级是否已存在（额外安全检查，防止并发）
            ProjectQualityVideoCatalogueDO existingNode = projectQualityVideoCatalogueMapper.selectOne(
                    new LambdaQueryWrapper<ProjectQualityVideoCatalogueDO>()
                            .eq(ProjectQualityVideoCatalogueDO::getProjectId, createReqVO.getProjectId())
                            .eq(ProjectQualityVideoCatalogueDO::getParentId, oldIdToNewId.get(node.getParentId()))
                            .eq(ProjectQualityVideoCatalogueDO::getName, node.getName())
                            .eq(ProjectQualityVideoCatalogueDO::getDictType, "qualitysafety_img_category")
                            .last("LIMIT 1")
            );

            Long newId;
            if (existingNode != null) {
                // 已存在，直接使用现有ID
                newId = existingNode.getId();
                log.debug("目录节点已存在，复用ID: {} -> {}", node.getId(), newId);
            } else {
                // 不存在，插入新节点
                ProjectQualityVideoCatalogueDO targetNode = new ProjectQualityVideoCatalogueDO();
                targetNode.setParentId(oldIdToNewId.get(node.getParentId()));
                targetNode.setName(node.getName());
                targetNode.setDictType("qualitysafety_img_category");
                targetNode.setProjectId(createReqVO.getProjectId());
                targetNode.setSort(node.getSort());

                projectQualityVideoCatalogueMapper.insert(targetNode);
                newId = targetNode.getId();
                log.debug("插入新目录节点: {} -> {}", node.getId(), newId);
            }

            // 记录映射关系
            oldIdToNewId.put(node.getId(), newId);

            // 如果当前节点就是目标节点，记录新ID
            if (node.getId().equals(createReqVO.getDirectoryId())) {
                newTargetId = newId;
            }
        }

        if (newTargetId == null) {
            throw new RuntimeException("未能找到目标节点的新ID，请检查数据");
        }

        return newTargetId;
    }

    /**
     * 获取从根节点到目标节点的路径（按根->叶子的顺序）
     */
    @Transactional(rollbackFor = Exception.class)
    public List<ProjectQualityVideoCatalogueDO> getAncestorsFromRoot(QualitySafetyFileSaveReqVO createReqVO) {
        List<ProjectQualityVideoCatalogueDO> path = new ArrayList<>();
        Long currentId = createReqVO.getDirectoryId();
        while (currentId != null && currentId != 0) {
            ProjectQualityVideoCatalogueDO node = projectQualityVideoCatalogueMapper.selectOne(new LambdaQueryWrapper<ProjectQualityVideoCatalogueDO>()
                    .eq(ProjectQualityVideoCatalogueDO::getId, currentId)
                    .eq(ProjectQualityVideoCatalogueDO::getDictType, "qualitysafety_file_category")
                    .eq(ProjectQualityVideoCatalogueDO::getProjectId, createReqVO.getProjectId())
            );
            if (node == null) break;
            path.add(node);
            currentId = node.getParentId();
            // 防止死循环
            if (path.size() > 100) throw new RuntimeException("目录层级过深");
        }
        Collections.reverse(path); // 变为根->叶子
        return path;
    }

    /**
     * 查找已存在的目录路径
     */
    @Transactional(rollbackFor = Exception.class)
    public Long findExistingDirectoryPath(QualitySafetyFileSaveReqVO createReqVO,
                                          List<ProjectQualityVideoCatalogueDO> ancestors) {
        Long currentParentId = 0L;
        Long targetId = null;

        for (int i = 0; i < ancestors.size(); i++) {
            ProjectQualityVideoCatalogueDO node = ancestors.get(i);

            // 查询当前层级是否存在
            ProjectQualityVideoCatalogueDO existingNode = projectQualityVideoCatalogueMapper.selectOne(
                    new LambdaQueryWrapper<ProjectQualityVideoCatalogueDO>()
                            .eq(ProjectQualityVideoCatalogueDO::getProjectId, createReqVO.getProjectId())
                            .eq(ProjectQualityVideoCatalogueDO::getParentId, currentParentId)
                            .eq(ProjectQualityVideoCatalogueDO::getName, node.getName())
                            .eq(ProjectQualityVideoCatalogueDO::getDictType, "qualitysafety_img_category")
                            .last("LIMIT 1")
            );

            if (existingNode == null) {
                // 某一层级不存在，整个路径就不存在
                return null;
            }

            currentParentId = existingNode.getId();

            // 如果是目标节点，记录ID
            if (node.getId().equals(createReqVO.getDirectoryId())) {
                targetId = existingNode.getId();
            }
        }

        return targetId;
    }
}
