package cn.iocoder.yudao.module.contract.service.reviewSign;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.module.contract.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.contract.controller.admin.reviewSign.vo.ReviewSignPageReqVO;
import cn.iocoder.yudao.module.contract.controller.admin.reviewSign.vo.ReviewSignRespVO;
import cn.iocoder.yudao.module.contract.controller.admin.reviewSign.vo.ReviewSignSaveReqVO;
import cn.iocoder.yudao.module.contract.dal.dataobject.reviewSign.ReviewSignDO;

import javax.validation.Valid;
import java.util.List;
import java.util.Map;

/**
 * 合同审签单 Service 接口
 *
 * @author xu
 */
public interface ReviewSignService {

    /**
     * 创建合同审签单
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createReviewSign(@Valid ReviewSignSaveReqVO createReqVO);

    /**
     * 更新合同审签单
     *
     * @param updateReqVO 更新信息
     */
    void updateReviewSign(@Valid ReviewSignSaveReqVO updateReqVO);

    /**
     * 删除合同审签单
     *
     * @param id 编号
     */
    void deleteReviewSign(Long id);

    /**
     * 批量删除合同审签单
     *
     * @param ids 编号
     */
    void deleteReviewSignListByIds(List<Long> ids);

    /**
     * 获得合同审签单
     *
     * @param id 编号
     * @return 合同审签单
     */
    ReviewSignRespVO getReviewSign(Long id,String processInstanceId);

    /**
     * 获得合同审签单分页
     *
     * @param pageReqVO 分页查询
     * @return 合同审签单分页
     */
    PageResult<ReviewSignDO> getReviewSignPage(ReviewSignPageReqVO pageReqVO);

    void updateStatusAndFormData(String status, String processInstanceId);

    /**
     * 节点扩展配置 - 流程结束后回写悬浮表单字段值到业务表
     *
     * @param id 业务表主键(对应 processInstance.businessKey)
     * @param fields 要回写的字段名 -> 值
     */
    void writeBackFields(Long id, Map<String, Object> fields);

    CommonResult<String> createContractReviewSign(LoginUser loginUser, ReviewSignSaveReqVO createReqVO);

    CommonResult<?> selectAccumulateOutsourceAmountByProjectNumber(@Valid ReviewSignPageReqVO createReqVO);
}
