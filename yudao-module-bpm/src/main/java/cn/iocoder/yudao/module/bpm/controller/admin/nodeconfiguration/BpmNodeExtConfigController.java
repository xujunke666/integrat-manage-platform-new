package cn.iocoder.yudao.module.bpm.controller.admin.nodeconfiguration;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.bpm.controller.admin.nodeconfiguration.vo.BpmNodeExtConfigRespVO;
import cn.iocoder.yudao.module.bpm.controller.admin.nodeconfiguration.vo.BpmNodeExtConfigSaveReqVO;
import cn.iocoder.yudao.module.bpm.service.nodeconfiguration.BpmNodeExtConfigService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;

import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;



/**
* 流程节点UI扩展配置表表控制层
*
* @author shiyi
*/
@Tag(name = "管理后台 - 节点扩展配置")
@RestController
@Validated
@RequestMapping("/bpm/node-ext")
public class BpmNodeExtConfigController {

    @Resource
    BpmNodeExtConfigService bpmNodeExtConfigService;


    @GetMapping("/list/{processDefinitionKey}")
    @Operation(summary = "获取运行时节点配置列表 (供前端签批详情组件动态渲染)")
    @PreAuthorize("@ss.hasPermission('bpm:node-ext:query')")
    public CommonResult<List<BpmNodeExtConfigRespVO>> selectNodeExtConfigList(
            @Parameter(description = "流程定义标识", required = true) @PathVariable("processDefinitionKey") String processDefinitionKey) {
        // 直接查数据库，返回配置了扩展信息的节点
        return success(bpmNodeExtConfigService.selectNodeExtConfigList(processDefinitionKey));
    }

    @GetMapping("/nodes/{processDefinitionKey}")
    @Operation(summary = "获取模型节点树及配置 (供配置页左侧树使用)")
    @PreAuthorize("@ss.hasPermission('bpm:node-ext:query')")
    public CommonResult<List<BpmNodeExtConfigRespVO>> selectLeftNode(
            @Parameter(description = "流程定义标识", required = true) @PathVariable("processDefinitionKey") String processDefinitionKey) {
        // 核心逻辑：解析 BpmnModel 获取所有 UserTask，然后与数据库的配置 left join 合并返回
        return success(bpmNodeExtConfigService.selectLeftNode(processDefinitionKey));
    }

    @PostMapping("/save")
    @Operation(summary = "保存节点扩展配置 (包含动态表单JSON入库)")
    @PreAuthorize("@ss.hasPermission('bpm:node-ext:create')")
    public CommonResult<Boolean> saveBpmNodeExtConfig(@Valid @RequestBody BpmNodeExtConfigSaveReqVO saveReqVO ) {
        // 核心逻辑：
        // 1. 如果 createReqVO 里的 formEnabled=true，先将 formConf 和 formFields 存入 bpm_form 表，拿到 formId
        // 2. 将整个 createReqVO INSERT ON DUPLICATE KEY UPDATE 到 bpm_node_ext_config 表;
        return success(bpmNodeExtConfigService.saveBpmNodeExtConfig(saveReqVO));
    }
}
