package cn.iocoder.yudao.module.qualitysafety.service.projectMediaFile;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.infra.controller.admin.file.vo.file.FileRespVO;
import cn.iocoder.yudao.module.infra.service.file.FileService;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.projectMediaFile.vo.ProjectMediaFilePageReqVO;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.projectMediaFile.vo.ProjectMediaFileRespVO;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.projectMediaFile.vo.ProjectMediaFileSaveReqVO;
import cn.iocoder.yudao.module.qualitysafety.dal.dataobject.projectMediaFile.ProjectMediaFileDO;
import cn.iocoder.yudao.module.qualitysafety.dal.dataobject.projectQualityVideoCatalogue.ProjectQualityVideoCatalogueDO;
import cn.iocoder.yudao.module.qualitysafety.dal.mysql.projectMediaFile.ProjectMediaFileMapper;
import cn.iocoder.yudao.module.qualitysafety.dal.mysql.projectQualityVideoCatalogue.ProjectQualityVideoCatalogueMapper;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.*;

import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;

@Service
@Slf4j
public class ProjectMediaFileServiceImpl implements ProjectMediaFileService {

    @Resource
    private ProjectMediaFileMapper projectMediaFileMapper;

    @Resource
    private FileService fileService;

    @Resource
    private ProjectQualityVideoCatalogueMapper projectQualityVideoCatalogueMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createProjectMediaFile(ProjectMediaFileSaveReqVO createReqVO) {
        List<ProjectMediaFileDO> saveList = new ArrayList<>();
        if (createReqVO.getFilePathList() != null && !createReqVO.getFilePathList().isEmpty()) {
            for (Object obj : createReqVO.getFilePathList()) {
                // 直接转换为 JSONObject（前提是元素就是 JSONObject 类型）
                JSONObject jsonObject = JSONObject.parseObject(JSON.toJSONString(obj));
                String name = jsonObject.getString("name");
                // 判断文件类型
                int mediaType = -1;
                if (isImage(name)) {
                    mediaType = 0; // 图片
                } else if (isVideo(name)) {
                    mediaType = 1; // 视频
                }
                ProjectMediaFileDO bean = new ProjectMediaFileDO();
                bean.setProjectId(createReqVO.getProjectId());
                bean.setDirectoryId(createReqVO.getDirectoryId());
                bean.setMediaType(mediaType);
                bean.setFilePath(JSON.toJSONString(Collections.singletonList(jsonObject.getString("id"))));
                bean.setFileName(StringUtils.isNotEmpty(createReqVO.getFileName()) ? createReqVO.getFileName() : jsonObject.getString("name"));
                bean.setFileType(createReqVO.getFileType());
                bean.setUploadTime(createReqVO.getUploadTime());
                bean.setCreator(SecurityFrameworkUtils.getLoginUserNickname());
                saveList.add(bean);
            }
        }
        projectMediaFileMapper.insertBatch(saveList);
        return 1L;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long updateProjectMediaFile(ProjectMediaFileSaveReqVO updateReqVO) {
        if (updateReqVO.getFilePathList() != null && !updateReqVO.getFilePathList().isEmpty()) {
            // 保存为 JSON 字符串
            // reqVO.setFilePath(JsonUtils.toJsonString(reqVO.getFilePathList()));
            for (Object obj : updateReqVO.getFilePathList()) {
                // 直接转换为 JSONObject（前提是元素就是 JSONObject 类型）
                JSONObject jsonObject = JSONObject.parseObject(JSON.toJSONString(obj));
                String name = jsonObject.getString("name");
                // 判断文件类型
                int mediaType = -1;
                if (isImage(name)) {
                    mediaType = 0; // 图片
                } else if (isVideo(name)) {
                    mediaType = 1; // 视频
                }
                ProjectMediaFileDO bean = new ProjectMediaFileDO();
                bean.setId(updateReqVO.getId());
                bean.setProjectId(updateReqVO.getProjectId());
                bean.setDirectoryId(updateReqVO.getDirectoryId());
                bean.setMediaType(mediaType);
                bean.setFilePath(JSON.toJSONString(Collections.singletonList(jsonObject.getString("id"))));
                bean.setFileName(StringUtils.isNotEmpty(updateReqVO.getFileName()) ? updateReqVO.getFileName() : jsonObject.getString("name"));
                bean.setFileType(updateReqVO.getFileType());
                bean.setUploadTime(updateReqVO.getUploadTime());
                bean.setUpdater(SecurityFrameworkUtils.getLoginUserNickname());
                projectMediaFileMapper.updateById(bean);
            }
        }
        return 1L;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteProjectMediaFile(Long id) {
        projectMediaFileMapper.deleteById(id);
    }

    @Override
    public ProjectMediaFileRespVO getProjectMediaFile(Long id) {
        ProjectMediaFileDO projectMediaFileDO = projectMediaFileMapper.selectById(id);
        ProjectMediaFileRespVO vo = BeanUtils.toBean(projectMediaFileDO, ProjectMediaFileRespVO.class);
        fillFileDetails(vo);
        return vo;
    }

    @Override
    public PageResult<ProjectMediaFileRespVO> selectProjectMediaFilePage(ProjectMediaFilePageReqVO pageReqVO) {
        // 构建查询条件
        MPJLambdaWrapperX<ProjectMediaFileDO> wrapper = new MPJLambdaWrapperX<ProjectMediaFileDO>();
        wrapper.selectAll(ProjectMediaFileDO.class);
        wrapper.selectAs(ProjectQualityVideoCatalogueDO::getName, ProjectMediaFileDO::getDirectoryName)
                .leftJoin(ProjectQualityVideoCatalogueDO.class, ProjectQualityVideoCatalogueDO::getId, ProjectMediaFileDO::getDirectoryId);
        wrapper.eq(pageReqVO.getProjectId() != null, ProjectMediaFileDO::getProjectId, pageReqVO.getProjectId())
                .in(pageReqVO.getDirectoryId() != null, ProjectMediaFileDO::getDirectoryId, getMenuCondition(pageReqVO.getDirectoryId()))
                .eq(pageReqVO.getMediaType() != null, ProjectMediaFileDO::getMediaType, pageReqVO.getMediaType())
                .like(StringUtils.isNotEmpty(pageReqVO.getFileName()), ProjectMediaFileDO::getFileName, pageReqVO.getFileName())
                .orderByDesc(ProjectMediaFileDO::getId);

        // 执行分页查询
        PageResult<ProjectMediaFileDO> pageResult = projectMediaFileMapper.selectJoinPage(pageReqVO, ProjectMediaFileDO.class, wrapper);
        // 转换 VO 并填充文件信息
        List<ProjectMediaFileRespVO> voList = BeanUtils.toBean(pageResult.getList(), ProjectMediaFileRespVO.class);
        voList.forEach(this::fillFileDetails);
        return BeanUtils.toBean(pageResult, ProjectMediaFileRespVO.class);
    }

    /**
     * 填充文件详情（URL 和列表）
     */
    private void fillFileDetails(ProjectMediaFileRespVO vo) {
        if (StringUtils.isEmpty(vo.getFilePath())) {
            return;
        }

        try {
            List<FileRespVO> files = parseFilePathToFileList(vo.getFilePath());
            if (CollUtil.isNotEmpty(files)) {
                // 设置第一个文件的 URL 作为封面或主要展示 URL
                vo.setFileUrl(files.get(0).getUrl());
                vo.setFilePathList(files);
            }
        } catch (Exception e) {
            log.warn("解析文件路径失败，ID: {}, filePath: {}", vo.getId(), vo.getFilePath(), e);
        }
    }

    /**
     * 解析 filePath JSON 字符串为 FileRespVO 列表
     * 兼容 JSONArray 和 JSONObject 两种格式
     */
    private List<FileRespVO> parseFilePathToFileList(String filePath) {
        if (StringUtils.isEmpty(filePath)) {
            return Collections.emptyList();
        }

        try {
            Object parsed = JSON.parse(filePath);
            JSONArray jsonArray;

            if (parsed instanceof JSONArray) {
                jsonArray = (JSONArray) parsed;
            } else if (parsed instanceof JSONObject) {
                // 兼容单个对象的情况，转换为数组处理
                jsonArray = new JSONArray();
                jsonArray.add((JSONObject) parsed);
            } else {
                log.warn("未知的文件格式: {}", filePath);
                return Collections.emptyList();
            }

            // 调用文件服务获取完整的文件信息（包括 URL）
            return fileService.getFiles(jsonArray);
        } catch (Exception e) {
            log.error("解析文件路径异常: {}", filePath, e);
            return Collections.emptyList();
        }
    }


    public static boolean isImage(String fileName) {
        String ext = fileName.substring(fileName.lastIndexOf(".") + 1).toLowerCase();
        return Arrays.asList("jpg", "jpeg", "png", "gif", "bmp", "webp", "svg").contains(ext);
    }

    public static boolean isVideo(String fileName) {
        String ext = fileName.substring(fileName.lastIndexOf(".") + 1).toLowerCase();
        return Arrays.asList("mp4", "mov", "avi", "mkv", "flv", "wmv", "webm").contains(ext);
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
}
