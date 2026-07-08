package cn.iocoder.yudao.module.bpm.service.nodeconfiguration;


import cn.iocoder.yudao.module.bpm.controller.admin.nodeconfiguration.vo.BpmNodeExtConfigRespVO;
import cn.iocoder.yudao.module.bpm.controller.admin.nodeconfiguration.vo.BpmNodeExtConfigSaveReqVO;
import cn.iocoder.yudao.module.bpm.dal.dataobject.nodeconfiguration.BpmNodeExtConfigDO;
import com.baomidou.mybatisplus.extension.service.IService;

import javax.validation.Valid;
import java.util.List;

/**
 * @author shiyi
 */
public interface BpmNodeExtConfigService extends IService<BpmNodeExtConfigDO>{

    List<BpmNodeExtConfigRespVO> selectNodeExtConfigList(String processDefinitionKey);




    List<BpmNodeExtConfigRespVO> selectLeftNode(String processDefinitionKey);





    Boolean saveBpmNodeExtConfig(@Valid BpmNodeExtConfigSaveReqVO saveReqVO );

    /**
     * 按流程定义 key 查询所有节点扩展配置 DO(给业务模块 listener 用)
     *
     * @param processDefinitionKey 流程定义 KEY
     * @return 节点扩展配置列表
     */
    List<BpmNodeExtConfigDO> selectNodeExtConfigDOList(String processDefinitionKey);
}
