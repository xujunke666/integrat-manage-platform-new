package cn.iocoder.yudao.module.person.service.info;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.person.controller.admin.info.vo.PersonInfoPageReqVO;
import cn.iocoder.yudao.module.person.controller.admin.info.vo.PersonInfoRespVO;
import cn.iocoder.yudao.module.person.controller.admin.info.vo.PersonInfoSaveReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.info.PersonInfoDO;

import javax.validation.Valid;
import java.util.List;
import java.util.Map;

/**
 * 人员信息 Service 接口
 *
 * @author xu
 */
public interface PersonInfoService {

    /**
     * 创建人员信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createInfo(@Valid PersonInfoSaveReqVO createReqVO);

    /**
     * 更新人员信息
     *
     * @param updateReqVO 更新信息
     */
    void updateInfo(@Valid PersonInfoSaveReqVO updateReqVO);

    /**
     * 删除人员信息
     *
     * @param id 编号
     */
    void deleteInfo(Long id);

    /**
    * 批量删除人员信息
    *
    * @param ids 编号
    */
    void deleteInfoListByIds(List<Long> ids);

    /**
     * 获得人员信息
     *
     * @param id 编号
     * @return 人员信息
     */
    PersonInfoRespVO getInfo(Long id);

    /**
     * 获得人员信息分页
     *
     * @param pageReqVO 分页查询
     * @return 人员信息分页
     */
    PageResult<PersonInfoRespVO> getInfoPage(PersonInfoPageReqVO pageReqVO);

    List<PersonInfoDO> selectByIds(List<Long> ids);

    /**
     * 获得人员信息列表（用于前端下拉选择，包含证书和职称信息）
     *
     * @return 人员信息列表
     */
    List<PersonInfoRespVO> getSimpleInfoList();

    /**
     * 获取审批人选择列表（绕过数据权限，用于 BPM 自选审批人场景）
     *
     * @return 人员信息列表（全量，不受数据权限限制）
     */
    List<PersonInfoRespVO> getApproverInfoList();

    /**
     * 获得人员信息签名（用于前端签批组件回显）
     * @param ids
     * @return
     */
    Map<Long, String> findUrlListByIds(List<Long> ids);

    String getPersonInfoByPositionName(String managerName);
}
