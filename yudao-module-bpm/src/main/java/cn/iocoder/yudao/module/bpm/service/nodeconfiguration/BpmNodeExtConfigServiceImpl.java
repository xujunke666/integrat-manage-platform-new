package cn.iocoder.yudao.module.bpm.service.nodeconfiguration;


import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.bpm.controller.admin.nodeconfiguration.vo.BpmNodeExtConfigRespVO;
import cn.iocoder.yudao.module.bpm.controller.admin.nodeconfiguration.vo.BpmNodeExtConfigSaveReqVO;
import cn.iocoder.yudao.module.bpm.dal.dataobject.nodeconfiguration.BpmNodeExtConfigDO;
import cn.iocoder.yudao.module.bpm.dal.mysql.nodeconfiguration.BpmNodeExtConfigMapper;
import cn.iocoder.yudao.module.bpm.framework.flowable.core.enums.BpmTaskCandidateStrategyEnum;
import cn.iocoder.yudao.module.bpm.framework.flowable.core.util.FlowableUtils;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.extern.slf4j.Slf4j;
import org.flowable.engine.RepositoryService;
import org.flowable.engine.repository.Model;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author shiyi
 */
@Service
@Slf4j
public class BpmNodeExtConfigServiceImpl extends ServiceImpl<BpmNodeExtConfigMapper, BpmNodeExtConfigDO> implements BpmNodeExtConfigService {


    @Resource
    BpmNodeExtConfigMapper nodeExtConfigMapper;

    @Resource
    RepositoryService repositoryService;


    @Override
    public List<BpmNodeExtConfigRespVO> selectNodeExtConfigList(String processDefinitionKey) {
        //TODO 根据前端传的processDefinitionKey 查询流程定义，然后获取所有 UserTask
        LambdaQueryWrapper<BpmNodeExtConfigDO> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(BpmNodeExtConfigDO::getProcessDefKey, processDefinitionKey);
        List<BpmNodeExtConfigDO> bpmNodeExtConfigDOS = nodeExtConfigMapper.selectList(lambdaQueryWrapper);
        //TODO 具体的SQL语句组装为 select * form bpm_node_ext_config where process_def_key = processDefinitionKey;
        //TODO 封装数据进行返回结果
        return bpmNodeExtConfigDOS.stream().map(item -> {
            BpmNodeExtConfigRespVO vo = BeanUtils.toBean(item, BpmNodeExtConfigRespVO.class);
            vo.setProcessDefKey(item.getProcessDefKey());
            return vo;
        }).collect(Collectors.toList());
    }

    @Override
    public List<BpmNodeExtConfigRespVO> selectLeftNode(String processDefinitionKey) {
        if (processDefinitionKey == null){
            return null;
        }
        //TODO  获取流程定义的JSON表单数据 表为act_ge_bytearray 目前考虑是如何通过processDefinitionKey 获取流程定义的JSON表单数据
        // 对应 act_re_model 表的 KEY_ 字段
        Model model = repositoryService.createModelQuery()
                .modelKey(processDefinitionKey)
                .modelTenantId(FlowableUtils.getTenantId())
                .singleResult();

        if (model == null) {
            log.warn("[selectLeftNode] 未找到流程模型，processDefinitionKey: {}", processDefinitionKey);
            return null;
        }
        // 2. 通过 model.getId() 查询 act_ge_bytearray 表，获取扩展的 JSON 数据
        // repositoryService.getModelEditorSourceExtra() 会自动使用 model.getId() 作为 ID_ 字段去查询 act_ge_bytearray 表
        byte[] editorSourceExtraBytes = repositoryService.getModelEditorSourceExtra(model.getId());

        if (editorSourceExtraBytes == null || editorSourceExtraBytes.length == 0) {
            log.warn("[selectLeftNode] 未找到模型的扩展数据，modelId: {}", model.getId());
            return null;
        }

        // 3. 将字节数组转换为 JSON 字符串，再转换为 JSONObject
        String jsonStr = new String(editorSourceExtraBytes);
        JSONObject jsonObject = JSONObject.parseObject(jsonStr);

        log.info("[selectLeftNode] 成功获取流程模型JSON数据，modelId: {}, processDefinitionKey: {}",
                model.getId(), processDefinitionKey);

        //TODO 准备一个空篮子，用来装所有找到的“审批人节点”。
        ArrayList<BpmNodeExtConfigRespVO> bpmNodeExtConfigList = new ArrayList<>();
        //TODO 开始拆套娃！parseNode用来套娃解析,解析后得到返回的节点列表
        recursiveParse(jsonObject,bpmNodeExtConfigList);
        log.info("[selectLeftNode] 找到 {} 个审批节点，processDefinitionKey: {}",
                bpmNodeExtConfigList.size(), processDefinitionKey);
        //TODO 去数据库查“便签纸”（已经配置过的数据） 对应的表是bpm_node_ext_config
        LambdaQueryWrapper<BpmNodeExtConfigDO> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(BpmNodeExtConfigDO::getProcessDefKey, processDefinitionKey);
        List<BpmNodeExtConfigDO> configDOS = nodeExtConfigMapper.selectList(lambdaQueryWrapper);
        Map<String, BpmNodeExtConfigDO> configDOMap = configDOS.stream().collect(Collectors.toMap(BpmNodeExtConfigDO::getTaskDefKey, item -> item));
        //TODO 合并绘本和便签纸（内存中的 Left Join ）具体做法为：
        //TODO 1.去数据库查出这个流程所有的“便签纸” ---
        //TODO 2.把数据库列表转成 Map，方便通过 taskDefKey 快速查找
        //TODO 3.内存 Left Join（连线配对） --- 意思就是数据配置表里面有就给数据库db表里面的节点装备上配置表的数据进去
        for (BpmNodeExtConfigRespVO config : bpmNodeExtConfigList){
            BpmNodeExtConfigDO bpmNodeExtConfigDO = configDOMap.get(config.getTaskDefKey());
            if (bpmNodeExtConfigDO != null){
                config.setId(bpmNodeExtConfigDO.getId());
                config.setProcessDefKey(bpmNodeExtConfigDO.getProcessDefKey());
                config.setTaskDefKey(bpmNodeExtConfigDO.getTaskDefKey());
                config.setNodeName(bpmNodeExtConfigDO.getNodeName());
                config.setIsEditable(bpmNodeExtConfigDO.getIsEditable());
                config.setSignEnabled(bpmNodeExtConfigDO.getSignEnabled());
                config.setSignOrder(bpmNodeExtConfigDO.getSignOrder());
                config.setSignPrintName(bpmNodeExtConfigDO.getSignPrintName());
                config.setFormEnabled(bpmNodeExtConfigDO.getFormEnabled());
                config.setFormId(bpmNodeExtConfigDO.getFormId());
                config.setFormConf(bpmNodeExtConfigDO.getFormConf());
                config.setFormFields(bpmNodeExtConfigDO.getFormFields());
            } else {
                config.setIsEditable(false);
                config.setSignEnabled(false);
                config.setSignOrder(0);
                config.setFormEnabled(false);
            }

        }
        //TODO 返回结果（1.只有审批节点人的数据等，没有配置的悬浮表单。2.有对应的审批人节点数据还有相对应的悬浮表单数据）
        return bpmNodeExtConfigList;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean saveBpmNodeExtConfig(BpmNodeExtConfigSaveReqVO saveReqVO) {
        // 1. 查询是否已有该节点的配置
        LambdaQueryWrapper<BpmNodeExtConfigDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BpmNodeExtConfigDO::getProcessDefKey, saveReqVO.getProcessDefKey())
               .eq(BpmNodeExtConfigDO::getTaskDefKey, saveReqVO.getTaskDefKey());
        BpmNodeExtConfigDO existing = nodeExtConfigMapper.selectOne(wrapper);

        if (existing != null) {
            existing.setNodeName(saveReqVO.getNodeName());
            existing.setIsEditable(saveReqVO.getIsEditable());
            existing.setSignEnabled(saveReqVO.getSignEnabled());
            existing.setSignOrder(saveReqVO.getSignOrder());
            existing.setSignPrintName(saveReqVO.getSignPrintName());
            existing.setFormEnabled(saveReqVO.getFormEnabled());
            existing.setFormConf(saveReqVO.getFormConf());
            existing.setFormFields(saveReqVO.getFormFields());
            existing.setBusinessTableName(saveReqVO.getBusinessTableName());
            nodeExtConfigMapper.updateById(existing);
            log.info("[saveBpmNodeExtConfig] 更新节点配置, id: {}, taskDefKey: {}", existing.getId(), saveReqVO.getTaskDefKey());
        } else {
            BpmNodeExtConfigDO newDO = BeanUtils.toBean(saveReqVO, BpmNodeExtConfigDO.class);
            newDO.setFormConf(saveReqVO.getFormConf());
            newDO.setFormFields(saveReqVO.getFormFields());
            newDO.setBusinessTableName(saveReqVO.getBusinessTableName());
            nodeExtConfigMapper.insert(newDO);
            log.info("[saveBpmNodeExtConfig] 新增节点配置, taskDefKey: {}", saveReqVO.getTaskDefKey());
        }

        return true;
    }

    @Override
    public List<BpmNodeExtConfigDO> selectNodeExtConfigDOList(String processDefinitionKey) {
        LambdaQueryWrapper<BpmNodeExtConfigDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BpmNodeExtConfigDO::getProcessDefKey, processDefinitionKey);
        return nodeExtConfigMapper.selectList(wrapper);
    }


    /**
     * 拆套娃的专属方法（带深度限制，防止栈溢出）
     *
     * @param node 当前节点
     * @param list 结果列表
     */
    private void recursiveParse(JSONObject node, List<BpmNodeExtConfigRespVO> list) {
        // 默认最大深度 100 层，超过则认为数据异常
        recursiveParse(node, list, 0, 100);
    }

    /**
     * 递归解析流程节点（内部方法，带深度控制）
     *
     * @param node 当前节点
     * @param list 结果列表
     * @param depth 当前递归深度
     * @param maxDepth 最大允许深度
     */
    private void recursiveParse(JSONObject node, List<BpmNodeExtConfigRespVO> list, int depth, int maxDepth) {
        // 1. 深度检查：防止栈溢出
        if (depth > maxDepth) {
            log.error("[recursiveParse] 流程节点嵌套过深，depth: {}, maxDepth: {}", depth, maxDepth);
            throw new IllegalStateException("流程节点嵌套层数超过限制（" + maxDepth + "层），请检查流程设计是否合理");
        }

        // 2. 空值检查
        if (node == null) {
            return;
        }

        String id = node.getString("id");
        Integer type = node.getInteger("type");
        String name = node.getString("name");

        // 3. 只收集【发起人(10)】和【审批人(11)】，跳过结束节点(1)和分支/并行节点(50/51/52)
        //    注意：递归遍历 childNode / conditionNodes 必须在 if 外面,否则遇到条件分支/并行分支
        //    这种"过路节点"时,会直接把整个子树丢掉,后面的审批人全回显不出来。
        if (type != null && (type == 10 || type == 11)) {
            BpmNodeExtConfigRespVO vo = new BpmNodeExtConfigRespVO();
            vo.setTaskDefKey(id);
            vo.setNodeName(name);

            // 提取审批人类型描述
            String strategyText = getStrategyText(node);
            vo.setRemark("配置类型：" + strategyText);

            list.add(vo);
        }

        // 4. 递归：继续拆下一个套娃 (childNode)
        if (node.containsKey("childNode")) {
            recursiveParse(node.getJSONObject("childNode"), list, depth + 1, maxDepth);
        }

        // 5. 递归：遍历分支节点下的每条分支(条件分支/并行分支都是这种结构)
        if (node.containsKey("conditionNodes")) {
            JSONArray branches = node.getJSONArray("conditionNodes");
            for (int i = 0; i < branches.size(); i++) {
                recursiveParse(branches.getJSONObject(i), list, depth + 1, maxDepth);
            }
        }
    }

    /**
     * 根据 candidateStrategy 翻译成通俗易懂的话
     * 从枚举类 BpmTaskCandidateStrategyEnum 中获取描述信息
     */
    private String getStrategyText(JSONObject node) {
        Integer strategy = node.getInteger("candidateStrategy");
        if (strategy == null) {
            return "未知";
        }

        // 从枚举类中获取对应的描述
        BpmTaskCandidateStrategyEnum strategyEnum = BpmTaskCandidateStrategyEnum.valueOf(strategy);
        if (strategyEnum != null) {
            return strategyEnum.getDescription();
        }

        // 如果枚举中没有找到，返回默认值
        return "其他模式(" + strategy + ")";
    }

}

