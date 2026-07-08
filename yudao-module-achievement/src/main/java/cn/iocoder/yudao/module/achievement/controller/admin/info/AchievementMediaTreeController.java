package cn.iocoder.yudao.module.achievement.controller.admin.info;

import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.achievement.controller.admin.info.vo.AchievementMediaTreeCountRespVO;
import cn.iocoder.yudao.module.achievement.controller.admin.info.vo.AchievementMediaTreeListReqVO;
import cn.iocoder.yudao.module.achievement.controller.admin.info.vo.AchievementMediaTreeRespVO;
import cn.iocoder.yudao.module.achievement.controller.admin.info.vo.AchievementMediaTreeSaveReqVO;
import cn.iocoder.yudao.module.achievement.dal.dataobject.info.AchievementMediaTreeDO;
import cn.iocoder.yudao.module.achievement.service.info.AchievementMediaTreeService;
import cn.iocoder.yudao.module.achievement.util.BaseDOUtils;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.starter.annotation.LogRecord;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.error;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.PROJECT_ID_AND_CATEGORY_BOTH_EMPTY;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.PROJECT_ID_REQUITED;
import static cn.iocoder.yudao.module.achievement.enums.LogRecordConstants.FAIL;
import static cn.iocoder.yudao.module.achievement.enums.LogRecordConstants.REQUEST_EXTRA;

@Tag(name = "成果技术审查 - 成果技术影像目录")
@RestController
@RequestMapping("/achievement/tree")
@Validated
public class AchievementMediaTreeController {
    private static final String TREE_TEMPLATE_MODULE = "目录模板管理";
    private static final String ACHIEVEMENT_TREE_MODULE = "成果技术影像目录";
    private static final Long TEMPLATE_PROJECT_ID = 0L;
    private static final Integer NS_TEMPLATE = 1;
    private static final Integer NS_PROJECT = 2;

    @Resource
    private AchievementMediaTreeService treeService;

    @PostMapping("/template/create")
    @Operation(summary = "创建目录模板节点")
    @PreAuthorize("@ss.hasPermission('project:tree-template:create')")
    @LogRecord(type = TREE_TEMPLATE_MODULE,
            subType = "创建模板节点",
            bizNo = "{{#treeId == null ? 0 : #treeId}}",
            success = "模板节点创建成功",
            fail = FAIL,
            extra = REQUEST_EXTRA)
    public CommonResult<Long> createTreeTemplate(@Valid @RequestBody AchievementMediaTreeSaveReqVO reqVO) {
        reqVO.setId(null);
        reqVO.setProjectId(TEMPLATE_PROJECT_ID);
        reqVO.setSource(NS_TEMPLATE);
        Long id = treeService.createTree(reqVO);
        LogRecordContext.putVariable("treeId", id);
        return success(id);
    }

    @PostMapping("/template/update")
    @Operation(summary = "更新模板节点")
    @PreAuthorize("@ss.hasPermission('project:tree-template:update')")
    @LogRecord(type = TREE_TEMPLATE_MODULE,
            subType = "修改模板节点",
            bizNo = "{{#reqVO.id != null ? #reqVO.id : 0}}",
            success = "模板节点修改成功",
            fail = FAIL,
            extra = REQUEST_EXTRA)
    public CommonResult<Boolean> updateTreeTemplate(@Valid @RequestBody AchievementMediaTreeSaveReqVO reqVO) {
        reqVO.setProjectId(TEMPLATE_PROJECT_ID);
        reqVO.setSource(null);
        treeService.updateTree(reqVO);
        return success(true);
    }

    @PostMapping("/template/delete")
    @Operation(summary = "删除模板节点")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('project:tree-template:delete')")
    @LogRecord(type = TREE_TEMPLATE_MODULE,
            subType = "删除模板节点",
            bizNo = "{{#id}}",
            success = "删除模板节点成功",
            fail = FAIL)
    public CommonResult<Boolean> deleteTreeTemplate(@RequestParam("id") Long id) {
        treeService.deleteTree(id, true);
        return success(true);
    }

    @PostMapping("/achievement/create")
    @Operation(summary = "创建目录节点")
    @PreAuthorize("@ss.hasPermission('project:achievement-tree:create')")
    @LogRecord(type = ACHIEVEMENT_TREE_MODULE,
            subType = "创建模板节点",
            bizNo = "{{#treeId == null ? 0 : #treeId}}",
            success = "节点创建成功",
            fail = FAIL,
            extra = REQUEST_EXTRA)
    public CommonResult<Long> createAchievementTree(@Valid @RequestBody AchievementMediaTreeSaveReqVO reqVO) {
        if (reqVO.getProjectId() == null || TEMPLATE_PROJECT_ID.equals(reqVO.getProjectId())) {
            throw exception(PROJECT_ID_REQUITED);
        }

        reqVO.setId(null);
        reqVO.setSource(NS_PROJECT);
        Long id = treeService.createTree(reqVO);
        LogRecordContext.putVariable("treeId", id);
        return success(id);
    }

    @PostMapping("/achievement/update")
    @Operation(summary = "更新节点")
    @PreAuthorize("@ss.hasPermission('project:achievement-tree:update')")
    @LogRecord(type = ACHIEVEMENT_TREE_MODULE,
            subType = "修改节点",
            bizNo = "{{#reqVO.id != null ? #reqVO.id : 0}}",
            success = "节点修改成功",
            fail = FAIL,
            extra = REQUEST_EXTRA)
    public CommonResult<Boolean> updateAchievementTree(@Valid @RequestBody AchievementMediaTreeSaveReqVO reqVO) {
        if (reqVO.getProjectId() == null || TEMPLATE_PROJECT_ID.equals(reqVO.getProjectId())) {
            throw exception(PROJECT_ID_REQUITED);
        }

        reqVO.setSource(null);
        treeService.updateTree(reqVO);
        return success(true);
    }

    @PostMapping("/achievement/delete")
    @Operation(summary = "删除节点")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('project:achievement-tree:delete')")
    @LogRecord(type = ACHIEVEMENT_TREE_MODULE,
            subType = "删除节点",
            bizNo = "{{#id}}",
            success = "删除节点成功",
            fail = FAIL)
    public CommonResult<Boolean> deleteAchievementTree(@RequestParam("id") Long id) {
        treeService.deleteTree(id, false);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得目录节点")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<AchievementMediaTreeRespVO> getTree(@RequestParam("id") Long id) {
        AchievementMediaTreeDO tree = treeService.getTree(id);
        return success(BeanUtils.toBean(tree, AchievementMediaTreeRespVO.class));
    }

    @GetMapping("/list")
    @Operation(summary = "获得目录列表")
    public CommonResult<List<AchievementMediaTreeRespVO>> getTreeList(@Valid AchievementMediaTreeListReqVO listReqVO) {
        if ((listReqVO.getProjectId() == null || TEMPLATE_PROJECT_ID.equals(listReqVO.getProjectId()))
            && StrUtil.isBlank(listReqVO.getProjectCategory())) {
            return error(PROJECT_ID_AND_CATEGORY_BOTH_EMPTY);
        }
        List<AchievementMediaTreeDO> treeDOList = treeService.getTreeList(listReqVO);
        BaseDOUtils.setOperatorList(treeDOList);
        return success(BeanUtils.toBean(treeDOList, AchievementMediaTreeRespVO.class));
    }

    @GetMapping("/list-counts")
    @Operation(summary = "获得带文件数的目录列表")
    public CommonResult<List<AchievementMediaTreeCountRespVO>> getTreeCountList(@Valid AchievementMediaTreeListReqVO listReqVO) {
        return success(treeService.getTreeCountList(listReqVO));
    }

    @GetMapping("/init")
    @Operation(summary = "初始化目录树", hidden = true)
    @PreAuthorize("@ss.hasPermission('project:achievement-tree:init')")
    public CommonResult<Boolean> initProjectTree(@RequestParam("projectId") Long projectId,
                                                 @RequestParam("projectCategory") String projectCategory) {
        treeService.initProjectTree(projectId, projectCategory);
        return success(true);
    }
}
