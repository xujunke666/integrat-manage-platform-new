package cn.iocoder.yudao.module.contract.service.projectPurchase;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.module.contract.controller.admin.projectPurchase.vo.ProjectPurchasePageReqVO;
import cn.iocoder.yudao.module.contract.controller.admin.projectPurchase.vo.ProjectPurchaseRespVO;
import cn.iocoder.yudao.module.contract.controller.admin.projectPurchase.vo.ProjectPurchaseSaveReqVO;
import cn.iocoder.yudao.module.contract.controller.admin.projectPurchase.vo.ProjectPurchaseSubmitReqVO;
import cn.iocoder.yudao.module.contract.dal.dataobject.projectPurchase.ProjectPurchaseDO;

import javax.validation.Valid;
import java.util.List;

/**
 * 合同管理-项目/采购评审 Service 接口
 *
 * @author xu
 */
public interface ProjectPurchaseService {

    /**
     * 创建合同管理-项目/采购评审
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProjectPurchase(@Valid ProjectPurchaseSaveReqVO createReqVO);

    /**
     * 更新合同管理-项目/采购评审
     *
     * @param updateReqVO 更新信息
     */
    void updateProjectPurchase(@Valid ProjectPurchaseSaveReqVO updateReqVO);

    /**
     * 删除合同管理-项目/采购评审
     *
     * @param id 编号
     */
    CommonResult<?> deleteProjectPurchase(Long id);

    /**
     * 批量删除合同管理-项目/采购评审
     *
     * @param ids 编号
     */
    void deleteProjectPurchaseListByIds(List<Long> ids);

    /**
     * 获得合同管理-项目/采购评审
     *
     * @param id 编号
     * @return 合同管理-项目/采购评审
     */
    Object getProjectPurchase(Long id,String processInstanceId);

    /**
     * 获得合同管理-项目/采购评审分页
     *
     * @param pageReqVO 分页查询
     * @return 合同管理-项目/采购评审分页
     */
    PageResult<ProjectPurchaseDO> getProjectPurchasePage(ProjectPurchasePageReqVO pageReqVO);

    Object selectProjectPurchaseDetailById(ProjectPurchaseRespVO projectPurchaseVo);

    CommonResult<?> selectProjectPurchaseDetailByBpmId(ProjectPurchaseRespVO projectPurchaseVo);

    CommonResult<?> selectDistinctProjectName(ProjectPurchaseRespVO projectPurchaseVo);

}
