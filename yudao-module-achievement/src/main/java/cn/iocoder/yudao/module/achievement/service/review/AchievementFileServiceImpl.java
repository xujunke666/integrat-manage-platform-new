package cn.iocoder.yudao.module.achievement.service.review;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.collection.CollectionUtils;
import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.AchievementFilePageReqVO;
import cn.iocoder.yudao.module.achievement.controller.admin.review.vo.AchievementFileRespVO;
import cn.iocoder.yudao.module.achievement.convert.review.AchievementFileConvert;
import cn.iocoder.yudao.module.achievement.dal.dataobject.review.AchievementFileDO;
import cn.iocoder.yudao.module.achievement.dal.mysql.review.AchievementFileMapper;
import cn.iocoder.yudao.module.infra.controller.admin.file.vo.file.FileRespVO;
import cn.iocoder.yudao.module.infra.service.file.FileService;
import com.alibaba.fastjson.JSONArray;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * 成果审查文件 Service 实现类
 *
 * @author wang
 */
@Service
@Validated
public class AchievementFileServiceImpl implements AchievementFileService {
    @Resource
    private AchievementFileMapper achievementFileMapper;

    @Resource
    private FileService fileService;

    @Override
    public AchievementFileDO getAchievementFile(Long id) {
        return achievementFileMapper.selectById(id);
    }

    @Override
    public PageResult<AchievementFileRespVO> getAchievementFilePage(AchievementFilePageReqVO pageReqVO) {
        Page<AchievementFileRespVO> page = new Page<>(pageReqVO.getPageNo(), pageReqVO.getPageSize());
        page = achievementFileMapper.selectFilePage(page, pageReqVO);
        setFileUrl(page.getRecords(), true);
        return new PageResult<>(page.getRecords(), page.getTotal());
    }

    @Override
    public List<AchievementFileRespVO> getListByAchievementId(Long achievementId) {
        List<AchievementFileDO> achievementFiles = achievementFileMapper.selectList(AchievementFileDO::getAchievementId, achievementId);
        return convertList(achievementFiles, false);
    }

    private JSONArray getFileIds(List<AchievementFileRespVO> achievementFiles, boolean withSeal) {
        List<Long> fileIds = new ArrayList<>();
        for (AchievementFileRespVO file : achievementFiles) {
            fileIds.add(file.getFileId());
            if (notZero(file.getInitFileId())) {
                fileIds.add((file.getInitFileId()));
            }
            if (withSeal && notZero(file.getSealedFileId())) {
                fileIds.add(file.getSealedFileId());
            }
        }
        JSONArray json = new JSONArray();
        json.addAll(fileIds);
        return new JSONArray(json);
    }

    private boolean notZero(Long l) {
        return l != null && l > 0L;
    }

    private List<AchievementFileRespVO> convertList(List<AchievementFileDO> files, boolean withSeal) {
        if (CollUtil.isEmpty(files)) {
            return Collections.EMPTY_LIST;
        }
        List<AchievementFileRespVO> respList = AchievementFileConvert.INSTANCE.convertList(files);
        setFileUrl(respList, false);
        return respList;
    }

    private void setFileUrl(List<AchievementFileRespVO> respList, boolean withSeal) {
        if (CollUtil.isEmpty(respList)) {
            return;
        }

        JSONArray fileIds = getFileIds(respList, withSeal);
        List<FileRespVO> infraFiles = fileService.getFiles(fileIds);
        Map<Long, String> mapUrl = CollectionUtils.convertMap(infraFiles, FileRespVO::getId, FileRespVO::getUrl);
        for (AchievementFileRespVO respVO : respList) {
            respVO.setUrl(mapUrl.getOrDefault(respVO.getFileId(), null));
            respVO.setInitUrl(mapUrl.getOrDefault(respVO.getInitFileId(), null));
            if (withSeal) {
                respVO.setSealedUrl(mapUrl.getOrDefault(respVO.getSealedFileId(), null));
            }
        }
    }
}
